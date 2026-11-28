package org.bytedeco.javacpp;

import com.apple.android.music.playback.C13449BR;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p118F9.C1365k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class Pointer implements AutoCloseable {
    static final Thread deallocatorThread;
    private static final Logger logger = Logger.create(Pointer.class);
    static final long maxBytes;
    static final long maxPhysicalBytes;
    static final int maxRetries;
    private static final ReferenceQueue<Pointer> referenceQueue;
    protected long address;
    protected long capacity;
    private Deallocator deallocator;
    protected long limit;
    protected long position;

    /* JADX INFO: compiled from: MusicApp */
    public static class CustomDeallocator extends DeallocatorReference {
        Method method;
        Pointer pointer;

        public CustomDeallocator(Pointer pointer) {
            super(pointer, null);
            this.pointer = null;
            this.method = null;
            this.deallocator = this;
            Class<?> cls = pointer.getClass();
            for (Method method : cls.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(Void.TYPE) && method.getName().equals("deallocate") && parameterTypes.length == 1 && Pointer.class.isAssignableFrom(parameterTypes[0])) {
                    method.setAccessible(true);
                    this.method = method;
                    break;
                }
            }
            if (this.method != null) {
                try {
                    Constructor<?> constructor = cls.getConstructor(Pointer.class);
                    constructor.setAccessible(true);
                    this.pointer = (Pointer) constructor.newInstance(pointer);
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            }
            throw new RuntimeException(new NoSuchMethodException("static void " + cls.getCanonicalName() + ".deallocate(" + Pointer.class.getCanonicalName() + ")"));
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
            try {
                this.method.invoke(null, this.pointer);
                this.pointer.setNull();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public String toString() {
            return getClass().getName() + "[pointer=" + this.pointer + ",method=" + this.method + "]";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Deallocator {
        void deallocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DeallocatorReference extends PhantomReference<Pointer> implements Deallocator, ReferenceCounter {
        static volatile DeallocatorReference head;
        static volatile long totalBytes;
        static volatile long totalCount;
        long bytes;
        AtomicInteger count;
        Deallocator deallocator;
        volatile DeallocatorReference next;
        volatile DeallocatorReference prev;

        public DeallocatorReference(Pointer pointer, Deallocator deallocator) {
            super(pointer, Pointer.referenceQueue);
            this.prev = this;
            this.next = this;
            this.deallocator = deallocator;
            long jSizeof = 0;
            if (pointer.capacity != 0 && Pointer.referenceQueue != null) {
                jSizeof = pointer.capacity * ((long) pointer.sizeof());
            }
            this.bytes = jSizeof;
            this.count = new AtomicInteger(0);
        }

        public final void add() {
            synchronized (DeallocatorReference.class) {
                try {
                    if (head == null) {
                        head = this;
                        this.next = null;
                        this.prev = null;
                    } else {
                        this.prev = null;
                        this.next = head;
                        DeallocatorReference deallocatorReference = this.next;
                        head = this;
                        deallocatorReference.prev = this;
                    }
                    totalBytes += this.bytes;
                    totalCount++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            super.clear();
            if (this.deallocator != null) {
                if (Pointer.logger.isDebugEnabled()) {
                    Pointer.logger.debug("Collecting " + this);
                }
                deallocate();
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public int count() {
            if (this.deallocator != null) {
                return this.count.get();
            }
            return -1;
        }

        public void deallocate() {
            Deallocator deallocator = this.deallocator;
            if (deallocator != null) {
                deallocator.deallocate();
                this.deallocator = null;
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public boolean release() {
            if (this.deallocator == null || this.count.decrementAndGet() > 0) {
                return false;
            }
            if (Pointer.logger.isDebugEnabled()) {
                Pointer.logger.debug("Releasing " + this);
            }
            deallocate();
            return true;
        }

        public final void remove() {
            if (this.prev == this && this.next == this) {
                return;
            }
            synchronized (DeallocatorReference.class) {
                try {
                    if (this.prev == null) {
                        head = this.next;
                    } else {
                        this.prev.next = this.next;
                    }
                    if (this.next != null) {
                        this.next.prev = this.prev;
                    }
                    this.next = this;
                    this.prev = this;
                    totalBytes -= this.bytes;
                    totalCount--;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public void retain() {
            if (this.deallocator != null) {
                this.count.incrementAndGet();
            }
        }

        public String toString() {
            return getClass().getName() + "[deallocator=" + this.deallocator + ",count=" + this.count + "]";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DeallocatorThread extends Thread {
        public DeallocatorThread() {
            super("JavaCPP Deallocator");
            setPriority(10);
            setDaemon(true);
            setContextClassLoader(null);
            start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    DeallocatorReference deallocatorReference = (DeallocatorReference) Pointer.referenceQueue.remove();
                    deallocatorReference.clear();
                    deallocatorReference.remove();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class NativeDeallocator extends DeallocatorReference {
        private long deallocatorAddress;
        private long ownerAddress;

        public NativeDeallocator(Pointer pointer, long j10, long j11) {
            super(pointer, null);
            this.deallocator = this;
            this.ownerAddress = j10;
            this.deallocatorAddress = j11;
        }

        private native void deallocate(long j10, long j11);

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
            long j10 = this.ownerAddress;
            if (j10 != 0) {
                long j11 = this.deallocatorAddress;
                if (j11 != 0) {
                    deallocate(j10, j11);
                    this.deallocatorAddress = 0L;
                    this.ownerAddress = 0L;
                }
            }
        }

        public long deallocatorAddress() {
            return this.deallocatorAddress;
        }

        public long ownerAddress() {
            return this.ownerAddress;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public String toString() {
            return getClass().getName() + "[ownerAddress=0x" + Long.toHexString(this.ownerAddress) + ",deallocatorAddress=0x" + Long.toHexString(this.deallocatorAddress) + "]";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ReferenceCounter {
        int count();

        boolean release();

        void retain();
    }

    static {
        long bytes;
        int i10;
        String lowerCase = System.getProperty("org.bytedeco.javacpp.noPointerGC", System.getProperty("org.bytedeco.javacpp.nopointergc", "false").toLowerCase()).toLowerCase();
        if (lowerCase.equals("true") || lowerCase.equals("t") || lowerCase.equals("")) {
            referenceQueue = null;
            deallocatorThread = null;
        } else {
            referenceQueue = new ReferenceQueue<>();
            deallocatorThread = new DeallocatorThread();
        }
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        String property = System.getProperty("org.bytedeco.javacpp.maxBytes", System.getProperty("org.bytedeco.javacpp.maxbytes"));
        if (property == null || property.length() <= 0) {
            bytes = jMaxMemory;
        } else {
            try {
                bytes = parseBytes(property, jMaxMemory);
            } catch (NumberFormatException e10) {
                throw new RuntimeException(e10);
            }
        }
        maxBytes = bytes;
        long bytes2 = bytes > 0 ? (3 * jMaxMemory) + bytes : 0L;
        String property2 = System.getProperty("org.bytedeco.javacpp.maxPhysicalBytes", System.getProperty("org.bytedeco.javacpp.maxphysicalbytes"));
        if (property2 != null && property2.length() > 0) {
            try {
                bytes2 = parseBytes(property2, jMaxMemory);
            } catch (NumberFormatException e11) {
                throw new RuntimeException(e11);
            }
        }
        maxPhysicalBytes = bytes2;
        String property3 = System.getProperty("org.bytedeco.javacpp.maxRetries", System.getProperty("org.bytedeco.javacpp.maxretries"));
        if (property3 == null || property3.length() <= 0) {
            i10 = 10;
        } else {
            try {
                i10 = Integer.parseInt(property3);
            } catch (NumberFormatException e12) {
                throw new RuntimeException(e12);
            }
        }
        maxRetries = i10;
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load Pointer: " + th2);
            }
        }
        String lowerCase2 = System.getProperty("org.bytedeco.javacpp.mxbean", "false").toLowerCase();
        if (lowerCase2.equals("true") || lowerCase2.equals("t") || lowerCase2.equals("")) {
            try {
                Class.forName("org.bytedeco.javacpp.tools.PointerBufferPoolMXBean").getDeclaredMethod("register", new Class[0]).invoke(null, new Object[0]);
            } catch (ReflectiveOperationException e13) {
                logger.warn("Could not register PointerBufferPoolMXBean: " + e13);
            }
        }
    }

    public Pointer() {
        this.address = 0L;
        this.position = 0L;
        this.limit = 0L;
        this.capacity = 0L;
        this.deallocator = null;
    }

    private native void allocate(Buffer buffer);

    private native ByteBuffer asDirectBuffer();

    @Name({"JavaCPP_availablePhysicalBytes"})
    public static native long availablePhysicalBytes();

    public static native Pointer calloc(long j10, long j11);

    public static void deallocateReferences() {
        DeallocatorReference deallocatorReference;
        while (true) {
            ReferenceQueue<Pointer> referenceQueue2 = referenceQueue;
            if (referenceQueue2 == null || (deallocatorReference = (DeallocatorReference) referenceQueue2.poll()) == null) {
                return;
            }
            deallocatorReference.clear();
            deallocatorReference.remove();
        }
    }

    public static String formatBytes(long j10) {
        if (j10 < 102400) {
            return j10 + "";
        }
        long j11 = j10 / 1024;
        if (j11 < 102400) {
            return j11 + "K";
        }
        long j12 = j11 / 1024;
        if (j12 < 102400) {
            return j12 + "M";
        }
        long j13 = j12 / 1024;
        if (j13 >= 102400) {
            return C1365k.m2298b(j13 / 1024, "T", new StringBuilder());
        }
        return j13 + "G";
    }

    public static native void free(Pointer pointer);

    @Name({"JavaCPP_getDirectBufferAddress"})
    public static native long getDirectBufferAddress(@Raw(withEnv = true) Buffer buffer);

    public static void interruptDeallocatorThread() {
        Thread thread = deallocatorThread;
        if (thread != null) {
            thread.interrupt();
        }
    }

    public static boolean isNull(Pointer pointer) {
        return pointer == null || pointer.address == 0;
    }

    public static native Pointer malloc(long j10);

    public static long maxBytes() {
        return maxBytes;
    }

    public static long maxPhysicalBytes() {
        return maxPhysicalBytes;
    }

    public static native Pointer memchr(Pointer pointer, int i10, long j10);

    public static native int memcmp(Pointer pointer, Pointer pointer2, long j10);

    public static native Pointer memcpy(Pointer pointer, Pointer pointer2, long j10);

    public static native Pointer memmove(Pointer pointer, Pointer pointer2, long j10);

    public static native Pointer memset(Pointer pointer, int i10, long j10);

    public static int offsetof(Class<? extends Pointer> cls, String str) {
        return Loader.offsetof(cls, str);
    }

    public static long parseBytes(String str, long j10) throws NumberFormatException {
        byte b10 = 1;
        int i10 = 0;
        while (i10 < str.length() && Character.isDigit(str.charAt(i10))) {
            i10++;
        }
        long j11 = Long.parseLong(str.substring(0, i10));
        String lowerCase = str.substring(i10).trim().toLowerCase();
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case 0:
                b10 = !lowerCase.equals("") ? (byte) -1 : (byte) 0;
                break;
            case 37:
                if (!lowerCase.equals("%")) {
                    b10 = -1;
                }
                break;
            case 103:
                b10 = !lowerCase.equals("g") ? (byte) -1 : (byte) 2;
                break;
            case 107:
                b10 = !lowerCase.equals("k") ? (byte) -1 : (byte) 3;
                break;
            case 109:
                b10 = !lowerCase.equals("m") ? (byte) -1 : (byte) 4;
                break;
            case C13449BR.displayTextTitle /* 116 */:
                b10 = !lowerCase.equals("t") ? (byte) -1 : (byte) 5;
                break;
            case 3291:
                b10 = !lowerCase.equals("gb") ? (byte) -1 : (byte) 6;
                break;
            case 3415:
                b10 = !lowerCase.equals("kb") ? (byte) -1 : (byte) 7;
                break;
            case 3477:
                b10 = !lowerCase.equals("mb") ? (byte) -1 : (byte) 8;
                break;
            case 3694:
                b10 = !lowerCase.equals("tb") ? (byte) -1 : (byte) 9;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return j11;
            case 1:
                return (j11 * j10) / 100;
            case 5:
            case 9:
                j11 *= 1024;
            case 2:
            case 6:
                j11 *= 1024;
            case 4:
            case 8:
                j11 *= 1024;
            case 3:
            case 7:
                return j11 * 1024;
            default:
                throw new NumberFormatException("Cannot parse into bytes: ".concat(str));
        }
    }

    @Name({"JavaCPP_physicalBytes"})
    public static native long physicalBytes();

    @Name({"JavaCPP_physicalBytes"})
    public static native long physicalBytesInaccurate(long j10);

    public static native Pointer realloc(Pointer pointer, long j10);

    public static int sizeof(Class<? extends Pointer> cls) {
        return Loader.sizeof(cls);
    }

    public static long totalBytes() {
        return DeallocatorReference.totalBytes;
    }

    public static long totalCount() {
        return DeallocatorReference.totalCount;
    }

    @Name({"JavaCPP_totalPhysicalBytes"})
    public static native long totalPhysicalBytes();

    @Name({"JavaCPP_trimMemory"})
    private static native boolean trimMemory();

    public static <P extends Pointer> P withDeallocator(P p8) {
        return (P) p8.deallocator(new CustomDeallocator(p8));
    }

    public long address() {
        return this.address;
    }

    public Buffer asBuffer() {
        return asByteBuffer();
    }

    public ByteBuffer asByteBuffer() {
        if (isNull()) {
            return null;
        }
        long j10 = this.limit;
        if (j10 > 0 && j10 < this.position) {
            StringBuilder sb2 = new StringBuilder("limit < position: (");
            sb2.append(this.limit);
            sb2.append(" < ");
            throw new IllegalArgumentException(C1365k.m2298b(this.position, ")", sb2));
        }
        int iSizeof = sizeof();
        Pointer pointer = new Pointer();
        pointer.address = this.address;
        long j11 = iSizeof;
        Pointer pointerPosition = pointer.position(this.position * j11);
        long j12 = this.limit;
        if (j12 <= 0) {
            j12 = 1 + this.position;
        }
        return pointerPosition.capacity(j11 * j12).asDirectBuffer().order(ByteOrder.nativeOrder());
    }

    public long capacity() {
        return this.capacity;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        releaseReference();
    }

    public void deallocate() {
        deallocate(true);
    }

    public Deallocator deallocator() {
        return this.deallocator;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return isNull();
        }
        if (obj.getClass() != getClass() && obj.getClass() != Pointer.class && getClass() != Pointer.class) {
            return false;
        }
        Pointer pointer = (Pointer) obj;
        return this.address == pointer.address && this.position == pointer.position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P fill(int i10) {
        long j10 = this.limit;
        if (j10 > 0 && j10 < this.position) {
            StringBuilder sb2 = new StringBuilder("limit < position: (");
            sb2.append(this.limit);
            sb2.append(" < ");
            throw new IllegalArgumentException(C1365k.m2298b(this.position, ")", sb2));
        }
        long jSizeof = sizeof();
        long j11 = this.limit;
        long j12 = j11 <= 0 ? 1L : j11 - this.position;
        this.position *= jSizeof;
        memset(this, i10, j12 * jSizeof);
        this.position /= jSizeof;
        return this;
    }

    public <P extends Pointer> P getPointer() {
        return (P) getPointer(0L);
    }

    public int hashCode() {
        return (int) this.address;
    }

    public void init(long j10, long j11, long j12, long j13) {
        this.address = j10;
        this.position = 0L;
        this.limit = j11;
        this.capacity = j11;
        if (j12 == 0 || j13 == 0) {
            return;
        }
        deallocator(new NativeDeallocator(this, j12, j13));
    }

    public long limit() {
        return this.limit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P offsetAddress(long j10) {
        this.address = (((long) sizeof()) * j10) + this.address;
        this.limit = Math.max(0L, this.limit - j10);
        this.capacity = Math.max(0L, this.capacity - j10);
        return this;
    }

    public long position() {
        return this.position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P put(Pointer pointer) {
        long j10 = pointer.limit;
        if (j10 > 0 && j10 < pointer.position) {
            StringBuilder sb2 = new StringBuilder("limit < position: (");
            sb2.append(pointer.limit);
            sb2.append(" < ");
            throw new IllegalArgumentException(C1365k.m2298b(pointer.position, ")", sb2));
        }
        int iSizeof = sizeof();
        long jSizeof = pointer.sizeof();
        long j11 = pointer.limit;
        long j12 = j11 <= 0 ? 1L : j11 - pointer.position;
        long j13 = iSizeof;
        this.position *= j13;
        pointer.position *= jSizeof;
        memcpy(this, pointer, j12 * jSizeof);
        this.position /= j13;
        pointer.position /= jSizeof;
        return this;
    }

    public int referenceCount() {
        ReferenceCounter referenceCounter = (ReferenceCounter) this.deallocator;
        if (referenceCounter != null) {
            return referenceCounter.count();
        }
        return -1;
    }

    public boolean releaseReference() {
        DeallocatorReference deallocatorReference = (DeallocatorReference) this.deallocator;
        if (deallocatorReference == null || !deallocatorReference.release()) {
            return false;
        }
        this.deallocator = null;
        this.address = 0L;
        deallocatorReference.clear();
        deallocatorReference.remove();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P retainReference() {
        ReferenceCounter referenceCounter = (ReferenceCounter) this.deallocator;
        if (referenceCounter != null) {
            referenceCounter.retain();
        }
        return this;
    }

    public void setNull() {
        this.address = 0L;
    }

    public String toString() {
        return getClass().getName() + "[address=0x" + Long.toHexString(this.address) + ",position=" + this.position + ",limit=" + this.limit + ",capacity=" + this.capacity + ",deallocator=" + this.deallocator + "]";
    }

    public <P extends Pointer> P zero() {
        return (P) fill(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P capacity(long j10) {
        this.limit = j10;
        this.capacity = j10;
        return this;
    }

    public void deallocate(boolean z10) {
        Deallocator deallocator = this.deallocator;
        DeallocatorReference deallocatorReference = (DeallocatorReference) deallocator;
        if (z10 && deallocator != null) {
            Logger logger2 = logger;
            if (logger2.isDebugEnabled()) {
                logger2.debug("Deallocating " + this);
            }
            this.deallocator.deallocate();
            this.deallocator = null;
            this.address = 0L;
        }
        if (deallocatorReference != null) {
            deallocatorReference.deallocator = null;
            deallocatorReference.clear();
            deallocatorReference.remove();
            deallocatorReference.deallocator = this.deallocator;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P deallocator(Deallocator deallocator) {
        long j10;
        long jPhysicalBytes;
        if (this.deallocator != null) {
            Logger logger2 = logger;
            if (logger2.isDebugEnabled()) {
                logger2.debug("Predeallocating " + this);
            }
            this.deallocator.deallocate();
            this.deallocator = null;
        }
        if (deallocator != null && !deallocator.equals(null)) {
            DeallocatorReference deallocatorReference = deallocator instanceof DeallocatorReference ? (DeallocatorReference) deallocator : new DeallocatorReference(this, deallocator);
            this.deallocator = deallocatorReference;
            if (referenceQueue != null) {
                synchronized (DeallocatorThread.class) {
                    try {
                        try {
                            long j11 = maxPhysicalBytes;
                            int i10 = 0;
                            if (j11 > 0) {
                                try {
                                    jPhysicalBytes = physicalBytesInaccurate(j11);
                                } catch (UnsatisfiedLinkError e10) {
                                    Logger logger3 = logger;
                                    if (logger3.isDebugEnabled()) {
                                        logger3.debug(e10.getMessage());
                                    }
                                    jPhysicalBytes = physicalBytes();
                                }
                            } else {
                                jPhysicalBytes = 0;
                            }
                            while (true) {
                                int i11 = i10 + 1;
                                try {
                                    if (i10 >= maxRetries) {
                                        break;
                                    }
                                    long j12 = maxBytes;
                                    if (j12 <= 0 || DeallocatorReference.totalBytes + deallocatorReference.bytes <= j12) {
                                        long j13 = maxPhysicalBytes;
                                        if (j13 <= 0 || jPhysicalBytes <= j13) {
                                            break;
                                        }
                                    }
                                    Logger logger4 = logger;
                                    if (logger4.isDebugEnabled()) {
                                        logger4.debug("Calling System.gc() and Pointer.trimMemory() in " + this);
                                    }
                                    System.gc();
                                    Thread.sleep(100L);
                                    trimMemory();
                                    jPhysicalBytes = maxPhysicalBytes > 0 ? physicalBytes() : 0L;
                                    i10 = i11;
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                } catch (UnsatisfiedLinkError e11) {
                                    long j14 = jPhysicalBytes;
                                    e = e11;
                                    j10 = j14;
                                    Logger logger5 = logger;
                                    if (logger5.isDebugEnabled()) {
                                        logger5.debug(e.getMessage());
                                    }
                                    jPhysicalBytes = j10;
                                }
                            }
                        } catch (InterruptedException unused2) {
                            jPhysicalBytes = 0;
                        }
                    } catch (UnsatisfiedLinkError e12) {
                        e = e12;
                        j10 = 0;
                    }
                    long j15 = maxBytes;
                    if (j15 > 0 && DeallocatorReference.totalBytes + deallocatorReference.bytes > j15) {
                        deallocate();
                        throw new OutOfMemoryError("Failed to allocate memory within limits: totalBytes (" + formatBytes(DeallocatorReference.totalBytes) + " + " + formatBytes(deallocatorReference.bytes) + ") > maxBytes (" + formatBytes(j15) + ")");
                    }
                    long j16 = maxPhysicalBytes;
                    if (j16 > 0 && jPhysicalBytes > j16) {
                        deallocate();
                        throw new OutOfMemoryError("Physical memory usage is too high: physicalBytes (" + formatBytes(jPhysicalBytes) + ") > maxPhysicalBytes (" + formatBytes(j16) + ")");
                    }
                    Logger logger6 = logger;
                    if (logger6.isDebugEnabled()) {
                        logger6.debug("Registering " + this);
                    }
                    deallocatorReference.add();
                }
            }
            Iterator<PointerScope> scopeIterator = PointerScope.getScopeIterator();
            if (scopeIterator != null) {
                while (scopeIterator.hasNext()) {
                    try {
                        scopeIterator.next().attach(this);
                        break;
                    } catch (IllegalArgumentException unused3) {
                    }
                }
            }
        }
        return this;
    }

    public <P extends Pointer> P getPointer(long j10) {
        return (P) getPointer(getClass(), j10);
    }

    public boolean isNull() {
        return this.address == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P limit(long j10) {
        this.limit = j10;
        return this;
    }

    public int offsetof(String str) {
        try {
            Class<?> cls = getClass();
            if (cls != Pointer.class) {
                return Loader.offsetof(cls, str);
            }
            return -1;
        } catch (ClassCastException | NullPointerException unused) {
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <P extends Pointer> P position(long j10) {
        this.position = j10;
        return this;
    }

    public int sizeof() {
        Class<?> cls = getClass();
        if (cls == Pointer.class || cls == BytePointer.class) {
            return 1;
        }
        return offsetof("sizeof");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ProxyDeallocator extends DeallocatorReference {
        Buffer buffer;
        Pointer pointer;

        public ProxyDeallocator(Pointer pointer, Buffer buffer) {
            super(pointer, null);
            this.deallocator = this;
            this.buffer = buffer;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public int count() {
            Pointer pointer = this.pointer;
            if (pointer != null) {
                return pointer.referenceCount();
            }
            return -1;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
            this.buffer = null;
            Pointer pointer = this.pointer;
            if (pointer != null) {
                pointer.deallocate();
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public boolean release() {
            Pointer pointer = this.pointer;
            if (pointer != null) {
                return pointer.releaseReference();
            }
            return false;
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public void retain() {
            Pointer pointer = this.pointer;
            if (pointer != null) {
                pointer.retainReference();
            }
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public String toString() {
            return getClass().getName() + "[buffer=" + this.buffer + ",pointer=" + this.pointer + "]";
        }

        public ProxyDeallocator(Pointer pointer, Pointer pointer2) {
            super(pointer, null);
            this.deallocator = this;
            this.pointer = pointer2;
        }
    }

    public <P extends Pointer> P getPointer(Class<P> cls) {
        return (P) getPointer(cls, 0L);
    }

    public <P extends Pointer> P getPointer(Class<P> cls, long j10) {
        try {
            P pNewInstance = cls.getDeclaredConstructor(Pointer.class).newInstance(this);
            long j11 = this.position;
            pNewInstance.position = j11 != 0 ? Math.max(0L, (j11 * ((long) sizeof())) / ((long) pNewInstance.sizeof())) : 0L;
            long j12 = this.limit;
            pNewInstance.limit = j12 != 0 ? Math.max(0L, (j12 * ((long) sizeof())) / ((long) pNewInstance.sizeof())) : 0L;
            long j13 = this.capacity;
            pNewInstance.capacity = j13 != 0 ? Math.max(0L, (j13 * ((long) sizeof())) / ((long) pNewInstance.sizeof())) : 0L;
            return (P) pNewInstance.offsetAddress(j10);
        } catch (ReflectiveOperationException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Pointer(Pointer pointer) {
        this.address = 0L;
        this.position = 0L;
        this.limit = 0L;
        this.capacity = 0L;
        this.deallocator = null;
        if (pointer != null) {
            this.address = pointer.address;
            this.position = pointer.position;
            this.limit = pointer.limit;
            this.capacity = pointer.capacity;
            if (pointer.deallocator != null) {
                this.deallocator = new ProxyDeallocator(this, pointer);
            }
        }
    }

    public Pointer(Buffer buffer) {
        this.address = 0L;
        this.position = 0L;
        this.limit = 0L;
        this.capacity = 0L;
        this.deallocator = null;
        if (buffer != null) {
            allocate(buffer);
        }
        if (isNull()) {
            return;
        }
        this.address -= (long) (sizeof() * buffer.position());
        this.position = buffer.position();
        this.limit = buffer.limit();
        this.capacity = buffer.capacity();
        this.deallocator = new ProxyDeallocator(this, buffer);
    }
}
