package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class Pointer implements java.lang.AutoCloseable {
    static final java.lang.Thread deallocatorThread = null;
    private static final org.bytedeco.javacpp.tools.Logger logger = null;
    static final long maxBytes = 0;
    static final long maxPhysicalBytes = 0;
    static final int maxRetries = 0;
    private static final java.lang.ref.ReferenceQueue<org.bytedeco.javacpp.Pointer> referenceQueue = null;
    protected long address;
    protected long capacity;
    private org.bytedeco.javacpp.Pointer.Deallocator deallocator;
    protected long limit;
    protected long position;

    /* JADX INFO: compiled from: MusicApp */
    public static class CustomDeallocator extends org.bytedeco.javacpp.Pointer.DeallocatorReference {
        java.lang.reflect.Method method;
        org.bytedeco.javacpp.Pointer pointer;

        public CustomDeallocator(org.bytedeco.javacpp.Pointer r12) {
                r11 = this;
                r0 = 0
                r11.<init>(r12, r0)
                r11.pointer = r0
                r11.method = r0
                r11.deallocator = r11
                java.lang.Class r0 = r12.getClass()
                java.lang.reflect.Method[] r1 = r0.getDeclaredMethods()
                int r2 = r1.length
                r3 = 0
                r4 = r3
            L15:
                java.lang.Class<org.bytedeco.javacpp.Pointer> r5 = org.bytedeco.javacpp.Pointer.class
                r6 = 1
                if (r4 >= r2) goto L56
                r7 = r1[r4]
                java.lang.Class[] r8 = r7.getParameterTypes()
                int r9 = r7.getModifiers()
                boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
                if (r9 == 0) goto L53
                java.lang.Class r9 = r7.getReturnType()
                java.lang.Class r10 = java.lang.Void.TYPE
                boolean r9 = r9.equals(r10)
                if (r9 == 0) goto L53
                java.lang.String r9 = r7.getName()
                java.lang.String r10 = "deallocate"
                boolean r9 = r9.equals(r10)
                if (r9 == 0) goto L53
                int r9 = r8.length
                if (r9 != r6) goto L53
                r8 = r8[r3]
                boolean r8 = r5.isAssignableFrom(r8)
                if (r8 == 0) goto L53
                r7.setAccessible(r6)
                r11.method = r7
                goto L56
            L53:
                int r4 = r4 + 1
                goto L15
            L56:
                java.lang.reflect.Method r1 = r11.method
                if (r1 == 0) goto L79
                java.lang.Class[] r1 = new java.lang.Class[]{r5}     // Catch: java.lang.Exception -> L72
                java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch: java.lang.Exception -> L72
                r0.setAccessible(r6)     // Catch: java.lang.Exception -> L72
                java.lang.Object[] r12 = new java.lang.Object[]{r12}     // Catch: java.lang.Exception -> L72
                java.lang.Object r12 = r0.newInstance(r12)     // Catch: java.lang.Exception -> L72
                org.bytedeco.javacpp.Pointer r12 = (org.bytedeco.javacpp.Pointer) r12     // Catch: java.lang.Exception -> L72
                r11.pointer = r12     // Catch: java.lang.Exception -> L72
                return
            L72:
                r11 = move-exception
                java.lang.RuntimeException r12 = new java.lang.RuntimeException
                r12.<init>(r11)
                throw r12
            L79:
                java.lang.RuntimeException r11 = new java.lang.RuntimeException
                java.lang.NoSuchMethodException r12 = new java.lang.NoSuchMethodException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "static void "
                r1.<init>(r2)
                java.lang.String r0 = r0.getCanonicalName()
                r1.append(r0)
                java.lang.String r0 = ".deallocate("
                r1.append(r0)
                java.lang.String r0 = r5.getCanonicalName()
                r1.append(r0)
                java.lang.String r0 = ")"
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                r12.<init>(r0)
                r11.<init>(r12)
                throw r11
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
                r3 = this;
                java.lang.reflect.Method r0 = r3.method     // Catch: java.lang.Exception -> L12
                org.bytedeco.javacpp.Pointer r1 = r3.pointer     // Catch: java.lang.Exception -> L12
                java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Exception -> L12
                r2 = 0
                r0.invoke(r2, r1)     // Catch: java.lang.Exception -> L12
                org.bytedeco.javacpp.Pointer r3 = r3.pointer     // Catch: java.lang.Exception -> L12
                r3.setNull()     // Catch: java.lang.Exception -> L12
                return
            L12:
                r3 = move-exception
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                r0.<init>(r3)
                throw r0
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class r1 = r2.getClass()
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                java.lang.String r1 = "[pointer="
                r0.append(r1)
                org.bytedeco.javacpp.Pointer r1 = r2.pointer
                r0.append(r1)
                java.lang.String r1 = ",method="
                r0.append(r1)
                java.lang.reflect.Method r2 = r2.method
                r0.append(r2)
                java.lang.String r2 = "]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Deallocator {
        void deallocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DeallocatorReference extends java.lang.ref.PhantomReference<org.bytedeco.javacpp.Pointer> implements org.bytedeco.javacpp.Pointer.Deallocator, org.bytedeco.javacpp.Pointer.ReferenceCounter {
        static volatile org.bytedeco.javacpp.Pointer.DeallocatorReference head;
        static volatile long totalBytes;
        static volatile long totalCount;
        long bytes;
        java.util.concurrent.atomic.AtomicInteger count;
        org.bytedeco.javacpp.Pointer.Deallocator deallocator;
        volatile org.bytedeco.javacpp.Pointer.DeallocatorReference next;
        volatile org.bytedeco.javacpp.Pointer.DeallocatorReference prev;

        public DeallocatorReference(org.bytedeco.javacpp.Pointer r5, org.bytedeco.javacpp.Pointer.Deallocator r6) {
                r4 = this;
                java.lang.ref.ReferenceQueue r0 = org.bytedeco.javacpp.Pointer.access$000()
                r4.<init>(r5, r0)
                r4.prev = r4
                r4.next = r4
                r4.deallocator = r6
                long r0 = r5.capacity
                r2 = 0
                int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r6 == 0) goto L24
                java.lang.ref.ReferenceQueue r6 = org.bytedeco.javacpp.Pointer.access$000()
                if (r6 == 0) goto L24
                long r0 = r5.capacity
                int r5 = r5.sizeof()
                long r5 = (long) r5
                long r2 = r0 * r5
            L24:
                r4.bytes = r2
                java.util.concurrent.atomic.AtomicInteger r5 = new java.util.concurrent.atomic.AtomicInteger
                r6 = 0
                r5.<init>(r6)
                r4.count = r5
                return
        }

        public final void add() {
                r5 = this;
                java.lang.Class<org.bytedeco.javacpp.Pointer$DeallocatorReference> r0 = org.bytedeco.javacpp.Pointer.DeallocatorReference.class
                monitor-enter(r0)
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = org.bytedeco.javacpp.Pointer.DeallocatorReference.head     // Catch: java.lang.Throwable -> Lf
                r2 = 0
                if (r1 != 0) goto L11
                org.bytedeco.javacpp.Pointer.DeallocatorReference.head = r5     // Catch: java.lang.Throwable -> Lf
                r5.next = r2     // Catch: java.lang.Throwable -> Lf
                r5.prev = r2     // Catch: java.lang.Throwable -> Lf
                goto L1d
            Lf:
                r5 = move-exception
                goto L2d
            L11:
                r5.prev = r2     // Catch: java.lang.Throwable -> Lf
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = org.bytedeco.javacpp.Pointer.DeallocatorReference.head     // Catch: java.lang.Throwable -> Lf
                r5.next = r1     // Catch: java.lang.Throwable -> Lf
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = r5.next     // Catch: java.lang.Throwable -> Lf
                org.bytedeco.javacpp.Pointer.DeallocatorReference.head = r5     // Catch: java.lang.Throwable -> Lf
                r1.prev = r5     // Catch: java.lang.Throwable -> Lf
            L1d:
                long r1 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes     // Catch: java.lang.Throwable -> Lf
                long r3 = r5.bytes     // Catch: java.lang.Throwable -> Lf
                long r1 = r1 + r3
                org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes = r1     // Catch: java.lang.Throwable -> Lf
                long r1 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalCount     // Catch: java.lang.Throwable -> Lf
                r3 = 1
                long r1 = r1 + r3
                org.bytedeco.javacpp.Pointer.DeallocatorReference.totalCount = r1     // Catch: java.lang.Throwable -> Lf
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                return
            L2d:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                throw r5
        }

        @Override // java.lang.ref.Reference
        public void clear() {
                r3 = this;
                super.clear()
                org.bytedeco.javacpp.Pointer$Deallocator r0 = r3.deallocator
                if (r0 == 0) goto L29
                org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Pointer.access$100()
                boolean r0 = r0.isDebugEnabled()
                if (r0 == 0) goto L26
                org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Pointer.access$100()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Collecting "
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.debug(r1)
            L26:
                r3.deallocate()
            L29:
                return
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public int count() {
                r1 = this;
                org.bytedeco.javacpp.Pointer$Deallocator r0 = r1.deallocator
                if (r0 == 0) goto Lb
                java.util.concurrent.atomic.AtomicInteger r1 = r1.count
                int r1 = r1.get()
                return r1
            Lb:
                r1 = -1
                return r1
        }

        public void deallocate() {
                r1 = this;
                org.bytedeco.javacpp.Pointer$Deallocator r0 = r1.deallocator
                if (r0 == 0) goto La
                r0.deallocate()
                r0 = 0
                r1.deallocator = r0
            La:
                return
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public boolean release() {
                r3 = this;
                org.bytedeco.javacpp.Pointer$Deallocator r0 = r3.deallocator
                if (r0 == 0) goto L30
                java.util.concurrent.atomic.AtomicInteger r0 = r3.count
                int r0 = r0.decrementAndGet()
                if (r0 > 0) goto L30
                org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Pointer.access$100()
                boolean r0 = r0.isDebugEnabled()
                if (r0 == 0) goto L2b
                org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Pointer.access$100()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Releasing "
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.debug(r1)
            L2b:
                r3.deallocate()
                r3 = 1
                return r3
            L30:
                r3 = 0
                return r3
        }

        public final void remove() {
                r5 = this;
                org.bytedeco.javacpp.Pointer$DeallocatorReference r0 = r5.prev
                if (r0 != r5) goto L9
                org.bytedeco.javacpp.Pointer$DeallocatorReference r0 = r5.next
                if (r0 != r5) goto L9
                return
            L9:
                java.lang.Class<org.bytedeco.javacpp.Pointer$DeallocatorReference> r0 = org.bytedeco.javacpp.Pointer.DeallocatorReference.class
                monitor-enter(r0)
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = r5.prev     // Catch: java.lang.Throwable -> L15
                if (r1 != 0) goto L17
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = r5.next     // Catch: java.lang.Throwable -> L15
                org.bytedeco.javacpp.Pointer.DeallocatorReference.head = r1     // Catch: java.lang.Throwable -> L15
                goto L1d
            L15:
                r5 = move-exception
                goto L3b
            L17:
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = r5.prev     // Catch: java.lang.Throwable -> L15
                org.bytedeco.javacpp.Pointer$DeallocatorReference r2 = r5.next     // Catch: java.lang.Throwable -> L15
                r1.next = r2     // Catch: java.lang.Throwable -> L15
            L1d:
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = r5.next     // Catch: java.lang.Throwable -> L15
                if (r1 == 0) goto L27
                org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = r5.next     // Catch: java.lang.Throwable -> L15
                org.bytedeco.javacpp.Pointer$DeallocatorReference r2 = r5.prev     // Catch: java.lang.Throwable -> L15
                r1.prev = r2     // Catch: java.lang.Throwable -> L15
            L27:
                r5.next = r5     // Catch: java.lang.Throwable -> L15
                r5.prev = r5     // Catch: java.lang.Throwable -> L15
                long r1 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes     // Catch: java.lang.Throwable -> L15
                long r3 = r5.bytes     // Catch: java.lang.Throwable -> L15
                long r1 = r1 - r3
                org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes = r1     // Catch: java.lang.Throwable -> L15
                long r1 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalCount     // Catch: java.lang.Throwable -> L15
                r3 = 1
                long r1 = r1 - r3
                org.bytedeco.javacpp.Pointer.DeallocatorReference.totalCount = r1     // Catch: java.lang.Throwable -> L15
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
                return
            L3b:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
                throw r5
        }

        @Override // org.bytedeco.javacpp.Pointer.ReferenceCounter
        public void retain() {
                r1 = this;
                org.bytedeco.javacpp.Pointer$Deallocator r0 = r1.deallocator
                if (r0 == 0) goto L9
                java.util.concurrent.atomic.AtomicInteger r1 = r1.count
                r1.incrementAndGet()
            L9:
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class r1 = r2.getClass()
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                java.lang.String r1 = "[deallocator="
                r0.append(r1)
                org.bytedeco.javacpp.Pointer$Deallocator r1 = r2.deallocator
                r0.append(r1)
                java.lang.String r1 = ",count="
                r0.append(r1)
                java.util.concurrent.atomic.AtomicInteger r2 = r2.count
                r0.append(r2)
                java.lang.String r2 = "]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DeallocatorThread extends java.lang.Thread {
        public DeallocatorThread() {
                r1 = this;
                java.lang.String r0 = "JavaCPP Deallocator"
                r1.<init>(r0)
                r0 = 10
                r1.setPriority(r0)
                r0 = 1
                r1.setDaemon(r0)
                r0 = 0
                r1.setContextClassLoader(r0)
                r1.start()
                return
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
                r0 = this;
            L0:
                java.lang.ref.ReferenceQueue r0 = org.bytedeco.javacpp.Pointer.access$000()     // Catch: java.lang.InterruptedException -> L11
                java.lang.ref.Reference r0 = r0.remove()     // Catch: java.lang.InterruptedException -> L11
                org.bytedeco.javacpp.Pointer$DeallocatorReference r0 = (org.bytedeco.javacpp.Pointer.DeallocatorReference) r0     // Catch: java.lang.InterruptedException -> L11
                r0.clear()     // Catch: java.lang.InterruptedException -> L11
                r0.remove()     // Catch: java.lang.InterruptedException -> L11
                goto L0
            L11:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class NativeDeallocator extends org.bytedeco.javacpp.Pointer.DeallocatorReference {
        private long deallocatorAddress;
        private long ownerAddress;

        public NativeDeallocator(org.bytedeco.javacpp.Pointer r2, long r3, long r5) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                r1.deallocator = r1
                r1.ownerAddress = r3
                r1.deallocatorAddress = r5
                return
        }

        private native void deallocate(long r1, long r3);

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
                r7 = this;
                long r0 = r7.ownerAddress
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto L15
                long r4 = r7.deallocatorAddress
                int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r6 == 0) goto L15
                r7.deallocate(r0, r4)
                r7.deallocatorAddress = r2
                r7.ownerAddress = r2
            L15:
                return
        }

        public long deallocatorAddress() {
                r2 = this;
                long r0 = r2.deallocatorAddress
                return r0
        }

        public long ownerAddress() {
                r2 = this;
                long r0 = r2.ownerAddress
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class r1 = r3.getClass()
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                java.lang.String r1 = "[ownerAddress=0x"
                r0.append(r1)
                long r1 = r3.ownerAddress
                java.lang.String r1 = java.lang.Long.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = ",deallocatorAddress=0x"
                r0.append(r1)
                long r1 = r3.deallocatorAddress
                java.lang.String r3 = java.lang.Long.toHexString(r1)
                r0.append(r3)
                java.lang.String r3 = "]"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ProxyDeallocator extends org.bytedeco.javacpp.Pointer.DeallocatorReference {
        java.nio.Buffer buffer;
        org.bytedeco.javacpp.Pointer pointer;

        public ProxyDeallocator(org.bytedeco.javacpp.Pointer r2, java.nio.Buffer r3) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                r1.deallocator = r1
                r1.buffer = r3
                return
        }

        public ProxyDeallocator(org.bytedeco.javacpp.Pointer r2, org.bytedeco.javacpp.Pointer r3) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                r1.deallocator = r1
                r1.pointer = r3
                return
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public int count() {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = r0.pointer
                if (r0 == 0) goto L9
                int r0 = r0.referenceCount()
                return r0
            L9:
                r0 = -1
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.Deallocator
        public void deallocate() {
                r1 = this;
                r0 = 0
                r1.buffer = r0
                org.bytedeco.javacpp.Pointer r1 = r1.pointer
                if (r1 == 0) goto La
                r1.deallocate()
            La:
                return
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public boolean release() {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = r0.pointer
                if (r0 == 0) goto L9
                boolean r0 = r0.releaseReference()
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference, org.bytedeco.javacpp.Pointer.ReferenceCounter
        public void retain() {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = r0.pointer
                if (r0 == 0) goto L7
                r0.retainReference()
            L7:
                return
        }

        @Override // org.bytedeco.javacpp.Pointer.DeallocatorReference
        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class r1 = r2.getClass()
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                java.lang.String r1 = "[buffer="
                r0.append(r1)
                java.nio.Buffer r1 = r2.buffer
                r0.append(r1)
                java.lang.String r1 = ",pointer="
                r0.append(r1)
                org.bytedeco.javacpp.Pointer r2 = r2.pointer
                r0.append(r2)
                java.lang.String r2 = "]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ReferenceCounter {
        int count();

        boolean release();

        void retain();
    }

    static {
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.Pointer.logger = r0
            java.lang.String r0 = "org.bytedeco.javacpp.nopointergc"
            java.lang.String r1 = "false"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r2 = "org.bytedeco.javacpp.noPointerGC"
            java.lang.String r0 = java.lang.System.getProperty(r2, r0)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r2 = "true"
            boolean r3 = r0.equals(r2)
            java.lang.String r4 = ""
            java.lang.String r5 = "t"
            r6 = 0
            if (r3 != 0) goto L47
            boolean r3 = r0.equals(r5)
            if (r3 != 0) goto L47
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L38
            goto L47
        L38:
            java.lang.ref.ReferenceQueue r0 = new java.lang.ref.ReferenceQueue
            r0.<init>()
            org.bytedeco.javacpp.Pointer.referenceQueue = r0
            org.bytedeco.javacpp.Pointer$DeallocatorThread r0 = new org.bytedeco.javacpp.Pointer$DeallocatorThread
            r0.<init>()
            org.bytedeco.javacpp.Pointer.deallocatorThread = r0
            goto L4b
        L47:
            org.bytedeco.javacpp.Pointer.referenceQueue = r6
            org.bytedeco.javacpp.Pointer.deallocatorThread = r6
        L4b:
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r7 = r0.maxMemory()
            java.lang.String r0 = "org.bytedeco.javacpp.maxbytes"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r3 = "org.bytedeco.javacpp.maxBytes"
            java.lang.String r0 = java.lang.System.getProperty(r3, r0)
            if (r0 == 0) goto L73
            int r3 = r0.length()
            if (r3 <= 0) goto L73
            long r9 = parseBytes(r0, r7)     // Catch: java.lang.NumberFormatException -> L6c
            goto L74
        L6c:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L73:
            r9 = r7
        L74:
            org.bytedeco.javacpp.Pointer.maxBytes = r9
            r11 = 0
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 <= 0) goto L80
            r11 = 3
            long r11 = r11 * r7
            long r11 = r11 + r9
        L80:
            java.lang.String r0 = "org.bytedeco.javacpp.maxphysicalbytes"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r3 = "org.bytedeco.javacpp.maxPhysicalBytes"
            java.lang.String r0 = java.lang.System.getProperty(r3, r0)
            if (r0 == 0) goto La0
            int r3 = r0.length()
            if (r3 <= 0) goto La0
            long r11 = parseBytes(r0, r7)     // Catch: java.lang.NumberFormatException -> L99
            goto La0
        L99:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        La0:
            org.bytedeco.javacpp.Pointer.maxPhysicalBytes = r11
            java.lang.String r0 = "org.bytedeco.javacpp.maxretries"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r3 = "org.bytedeco.javacpp.maxRetries"
            java.lang.String r0 = java.lang.System.getProperty(r3, r0)
            if (r0 == 0) goto Lc2
            int r3 = r0.length()
            if (r3 <= 0) goto Lc2
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> Lbb
            goto Lc4
        Lbb:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        Lc2:
            r0 = 10
        Lc4:
            org.bytedeco.javacpp.Pointer.maxRetries = r0
            org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> Lca
            goto Le6
        Lca:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r3 = org.bytedeco.javacpp.Pointer.logger
            boolean r3 = r3.isDebugEnabled()
            if (r3 == 0) goto Le6
            org.bytedeco.javacpp.tools.Logger r3 = org.bytedeco.javacpp.Pointer.logger
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Could not load Pointer: "
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r3.debug(r0)
        Le6:
            java.lang.String r0 = "org.bytedeco.javacpp.mxbean"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            java.lang.String r0 = r0.toLowerCase()
            boolean r1 = r0.equals(r2)
            if (r1 != 0) goto L102
            boolean r1 = r0.equals(r5)
            if (r1 != 0) goto L102
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L12b
        L102:
            java.lang.String r0 = "org.bytedeco.javacpp.tools.PointerBufferPoolMXBean"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.ReflectiveOperationException -> L117
            java.lang.String r1 = "register"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.ReflectiveOperationException -> L117
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r3)     // Catch: java.lang.ReflectiveOperationException -> L117
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.ReflectiveOperationException -> L117
            r0.invoke(r6, r1)     // Catch: java.lang.ReflectiveOperationException -> L117
            goto L12b
        L117:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Pointer.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not register PointerBufferPoolMXBean: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.warn(r0)
        L12b:
            return
    }

    public Pointer() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.address = r0
            r2.position = r0
            r2.limit = r0
            r2.capacity = r0
            r0 = 0
            r2.deallocator = r0
            return
    }

    public Pointer(java.nio.Buffer r5) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.address = r0
            r4.position = r0
            r4.limit = r0
            r4.capacity = r0
            r0 = 0
            r4.deallocator = r0
            if (r5 == 0) goto L15
            r4.allocate(r5)
        L15:
            boolean r0 = r4.isNull()
            if (r0 != 0) goto L46
            long r0 = r4.address
            int r2 = r5.position()
            int r3 = r4.sizeof()
            int r3 = r3 * r2
            long r2 = (long) r3
            long r0 = r0 - r2
            r4.address = r0
            int r0 = r5.position()
            long r0 = (long) r0
            r4.position = r0
            int r0 = r5.limit()
            long r0 = (long) r0
            r4.limit = r0
            int r0 = r5.capacity()
            long r0 = (long) r0
            r4.capacity = r0
            org.bytedeco.javacpp.Pointer$ProxyDeallocator r0 = new org.bytedeco.javacpp.Pointer$ProxyDeallocator
            r0.<init>(r4, r5)
            r4.deallocator = r0
        L46:
            return
    }

    public Pointer(org.bytedeco.javacpp.Pointer r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.address = r0
            r2.position = r0
            r2.limit = r0
            r2.capacity = r0
            r0 = 0
            r2.deallocator = r0
            if (r3 == 0) goto L2d
            long r0 = r3.address
            r2.address = r0
            long r0 = r3.position
            r2.position = r0
            long r0 = r3.limit
            r2.limit = r0
            long r0 = r3.capacity
            r2.capacity = r0
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r3.deallocator
            if (r0 == 0) goto L2d
            org.bytedeco.javacpp.Pointer$ProxyDeallocator r0 = new org.bytedeco.javacpp.Pointer$ProxyDeallocator
            r0.<init>(r2, r3)
            r2.deallocator = r0
        L2d:
            return
    }

    public static /* synthetic */ java.lang.ref.ReferenceQueue access$000() {
            java.lang.ref.ReferenceQueue<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.referenceQueue
            return r0
    }

    public static /* synthetic */ org.bytedeco.javacpp.tools.Logger access$100() {
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Pointer.logger
            return r0
    }

    private native void allocate(java.nio.Buffer r1);

    private native java.nio.ByteBuffer asDirectBuffer();

    @org.bytedeco.javacpp.annotation.Name({"JavaCPP_availablePhysicalBytes"})
    public static native long availablePhysicalBytes();

    public static native org.bytedeco.javacpp.Pointer calloc(long r0, long r2);

    public static void deallocateReferences() {
        L0:
            java.lang.ref.ReferenceQueue<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.referenceQueue
            if (r0 == 0) goto L13
            java.lang.ref.Reference r0 = r0.poll()
            org.bytedeco.javacpp.Pointer$DeallocatorReference r0 = (org.bytedeco.javacpp.Pointer.DeallocatorReference) r0
            if (r0 == 0) goto L13
            r0.clear()
            r0.remove()
            goto L0
        L13:
            return
    }

    public static java.lang.String formatBytes(long r5) {
            r0 = 102400(0x19000, double:5.05923E-319)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L19
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = ""
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
        L19:
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 / r2
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 >= 0) goto L32
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "K"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
        L32:
            long r5 = r5 / r2
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 >= 0) goto L49
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "M"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
        L49:
            long r5 = r5 / r2
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto L60
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "G"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
        L60:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r5 = r5 / r2
            java.lang.String r1 = "T"
            java.lang.String r5 = F9.k.b(r5, r1, r0)
            return r5
    }

    public static native void free(org.bytedeco.javacpp.Pointer r0);

    @org.bytedeco.javacpp.annotation.Name({"JavaCPP_getDirectBufferAddress"})
    public static native long getDirectBufferAddress(@org.bytedeco.javacpp.annotation.Raw(withEnv = true) java.nio.Buffer r0);

    public static void interruptDeallocatorThread() {
            java.lang.Thread r0 = org.bytedeco.javacpp.Pointer.deallocatorThread
            if (r0 == 0) goto L7
            r0.interrupt()
        L7:
            return
    }

    public static boolean isNull(org.bytedeco.javacpp.Pointer r4) {
            if (r4 == 0) goto Ld
            long r0 = r4.address
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lb
            goto Ld
        Lb:
            r4 = 0
            return r4
        Ld:
            r4 = 1
            return r4
    }

    public static native org.bytedeco.javacpp.Pointer malloc(long r0);

    public static long maxBytes() {
            long r0 = org.bytedeco.javacpp.Pointer.maxBytes
            return r0
    }

    public static long maxPhysicalBytes() {
            long r0 = org.bytedeco.javacpp.Pointer.maxPhysicalBytes
            return r0
    }

    public static native org.bytedeco.javacpp.Pointer memchr(org.bytedeco.javacpp.Pointer r0, int r1, long r2);

    public static native int memcmp(org.bytedeco.javacpp.Pointer r0, org.bytedeco.javacpp.Pointer r1, long r2);

    public static native org.bytedeco.javacpp.Pointer memcpy(org.bytedeco.javacpp.Pointer r0, org.bytedeco.javacpp.Pointer r1, long r2);

    public static native org.bytedeco.javacpp.Pointer memmove(org.bytedeco.javacpp.Pointer r0, org.bytedeco.javacpp.Pointer r1, long r2);

    public static native org.bytedeco.javacpp.Pointer memset(org.bytedeco.javacpp.Pointer r0, int r1, long r2);

    public static int offsetof(java.lang.Class<? extends org.bytedeco.javacpp.Pointer> r0, java.lang.String r1) {
            int r0 = org.bytedeco.javacpp.Loader.offsetof(r0, r1)
            return r0
    }

    public static long parseBytes(java.lang.String r9, long r10) throws java.lang.NumberFormatException {
            r0 = 1
            r1 = 0
            r2 = r1
        L3:
            int r3 = r9.length()
            if (r2 >= r3) goto L16
            char r3 = r9.charAt(r2)
            boolean r3 = java.lang.Character.isDigit(r3)
            if (r3 != 0) goto L14
            goto L16
        L14:
            int r2 = r2 + r0
            goto L3
        L16:
            java.lang.String r3 = r9.substring(r1, r2)
            long r3 = java.lang.Long.parseLong(r3)
            java.lang.String r2 = r9.substring(r2)
            java.lang.String r2 = r2.trim()
            java.lang.String r2 = r2.toLowerCase()
            r2.getClass()
            r5 = 1024(0x400, double:5.06E-321)
            r7 = -1
            int r8 = r2.hashCode()
            switch(r8) {
                case 0: goto L9e;
                case 37: goto L95;
                case 103: goto L8a;
                case 107: goto L7f;
                case 109: goto L74;
                case 116: goto L69;
                case 3291: goto L5e;
                case 3415: goto L53;
                case 3477: goto L47;
                case 3694: goto L3a;
                default: goto L37;
            }
        L37:
            r0 = r7
            goto La8
        L3a:
            java.lang.String r0 = "tb"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L43
            goto L37
        L43:
            r0 = 9
            goto La8
        L47:
            java.lang.String r0 = "mb"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L50
            goto L37
        L50:
            r0 = 8
            goto La8
        L53:
            java.lang.String r0 = "kb"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L5c
            goto L37
        L5c:
            r0 = 7
            goto La8
        L5e:
            java.lang.String r0 = "gb"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L67
            goto L37
        L67:
            r0 = 6
            goto La8
        L69:
            java.lang.String r0 = "t"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L72
            goto L37
        L72:
            r0 = 5
            goto La8
        L74:
            java.lang.String r0 = "m"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7d
            goto L37
        L7d:
            r0 = 4
            goto La8
        L7f:
            java.lang.String r0 = "k"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L88
            goto L37
        L88:
            r0 = 3
            goto La8
        L8a:
            java.lang.String r0 = "g"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L93
            goto L37
        L93:
            r0 = 2
            goto La8
        L95:
            java.lang.String r1 = "%"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto La8
            goto L37
        L9e:
            java.lang.String r0 = ""
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto La7
            goto L37
        La7:
            r0 = r1
        La8:
            switch(r0) {
                case 0: goto Lc0;
                case 1: goto Lbc;
                case 2: goto Lb8;
                case 3: goto Lba;
                case 4: goto Lb9;
                case 5: goto Lb7;
                case 6: goto Lb8;
                case 7: goto Lba;
                case 8: goto Lb9;
                case 9: goto Lb7;
                default: goto Lab;
            }
        Lab:
            java.lang.NumberFormatException r10 = new java.lang.NumberFormatException
            java.lang.String r11 = "Cannot parse into bytes: "
            java.lang.String r9 = r11.concat(r9)
            r10.<init>(r9)
            throw r10
        Lb7:
            long r3 = r3 * r5
        Lb8:
            long r3 = r3 * r5
        Lb9:
            long r3 = r3 * r5
        Lba:
            long r3 = r3 * r5
            return r3
        Lbc:
            long r3 = r3 * r10
            r9 = 100
            long r3 = r3 / r9
        Lc0:
            return r3
    }

    @org.bytedeco.javacpp.annotation.Name({"JavaCPP_physicalBytes"})
    public static native long physicalBytes();

    @org.bytedeco.javacpp.annotation.Name({"JavaCPP_physicalBytes"})
    public static native long physicalBytesInaccurate(long r0);

    public static native org.bytedeco.javacpp.Pointer realloc(org.bytedeco.javacpp.Pointer r0, long r1);

    public static int sizeof(java.lang.Class<? extends org.bytedeco.javacpp.Pointer> r0) {
            int r0 = org.bytedeco.javacpp.Loader.sizeof(r0)
            return r0
    }

    public static long totalBytes() {
            long r0 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes
            return r0
    }

    public static long totalCount() {
            long r0 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalCount
            return r0
    }

    @org.bytedeco.javacpp.annotation.Name({"JavaCPP_totalPhysicalBytes"})
    public static native long totalPhysicalBytes();

    @org.bytedeco.javacpp.annotation.Name({"JavaCPP_trimMemory"})
    private static native boolean trimMemory();

    public static <P extends org.bytedeco.javacpp.Pointer> P withDeallocator(P r1) {
            org.bytedeco.javacpp.Pointer$CustomDeallocator r0 = new org.bytedeco.javacpp.Pointer$CustomDeallocator
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r1.deallocator(r0)
            return r1
    }

    public long address() {
            r2 = this;
            long r0 = r2.address
            return r0
    }

    public java.nio.Buffer asBuffer() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.asByteBuffer()
            return r0
    }

    public java.nio.ByteBuffer asByteBuffer() {
            r8 = this;
            boolean r0 = r8.isNull()
            if (r0 == 0) goto L8
            r8 = 0
            return r8
        L8:
            long r0 = r8.limit
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L36
            long r4 = r8.position
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L17
            goto L36
        L17:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "limit < position: ("
            r1.<init>(r2)
            long r2 = r8.limit
            r1.append(r2)
            java.lang.String r2 = " < "
            r1.append(r2)
            long r2 = r8.position
            java.lang.String r8 = ")"
            java.lang.String r8 = F9.k.b(r2, r8, r1)
            r0.<init>(r8)
            throw r0
        L36:
            int r0 = r8.sizeof()
            org.bytedeco.javacpp.Pointer r1 = new org.bytedeco.javacpp.Pointer
            r1.<init>()
            long r4 = r8.address
            r1.address = r4
            long r4 = (long) r0
            long r6 = r8.position
            long r6 = r6 * r4
            org.bytedeco.javacpp.Pointer r0 = r1.position(r6)
            long r6 = r8.limit
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 > 0) goto L56
            long r1 = r8.position
            r6 = 1
            long r6 = r6 + r1
        L56:
            long r4 = r4 * r6
            org.bytedeco.javacpp.Pointer r8 = r0.capacity(r4)
            java.nio.ByteBuffer r8 = r8.asDirectBuffer()
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r8 = r8.order(r0)
            return r8
    }

    public long capacity() {
            r2 = this;
            long r0 = r2.capacity
            return r0
    }

    public <P extends org.bytedeco.javacpp.Pointer> P capacity(long r1) {
            r0 = this;
            r0.limit = r1
            r0.capacity = r1
            return r0
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r0 = this;
            r0.releaseReference()
            return
    }

    public void deallocate() {
            r1 = this;
            r0 = 1
            r1.deallocate(r0)
            return
    }

    public void deallocate(boolean r6) {
            r5 = this;
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r5.deallocator
            r1 = r0
            org.bytedeco.javacpp.Pointer$DeallocatorReference r1 = (org.bytedeco.javacpp.Pointer.DeallocatorReference) r1
            r2 = 0
            if (r6 == 0) goto L2e
            if (r0 == 0) goto L2e
            org.bytedeco.javacpp.tools.Logger r6 = org.bytedeco.javacpp.Pointer.logger
            boolean r0 = r6.isDebugEnabled()
            if (r0 == 0) goto L23
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Deallocating "
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r6.debug(r0)
        L23:
            org.bytedeco.javacpp.Pointer$Deallocator r6 = r5.deallocator
            r6.deallocate()
            r5.deallocator = r2
            r3 = 0
            r5.address = r3
        L2e:
            if (r1 == 0) goto L3c
            r1.deallocator = r2
            r1.clear()
            r1.remove()
            org.bytedeco.javacpp.Pointer$Deallocator r5 = r5.deallocator
            r1.deallocator = r5
        L3c:
            return
    }

    public org.bytedeco.javacpp.Pointer.Deallocator deallocator() {
            r0 = this;
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r0.deallocator
            return r0
    }

    public <P extends org.bytedeco.javacpp.Pointer> P deallocator(org.bytedeco.javacpp.Pointer.Deallocator r15) {
            r14 = this;
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r14.deallocator
            r1 = 0
            if (r0 == 0) goto L25
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Pointer.logger
            boolean r2 = r0.isDebugEnabled()
            if (r2 == 0) goto L1e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Predeallocating "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r0.debug(r2)
        L1e:
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r14.deallocator
            r0.deallocate()
            r14.deallocator = r1
        L25:
            if (r15 == 0) goto L1a5
            boolean r0 = r15.equals(r1)
            if (r0 != 0) goto L1a5
            boolean r0 = r15 instanceof org.bytedeco.javacpp.Pointer.DeallocatorReference
            if (r0 == 0) goto L34
            org.bytedeco.javacpp.Pointer$DeallocatorReference r15 = (org.bytedeco.javacpp.Pointer.DeallocatorReference) r15
            goto L3a
        L34:
            org.bytedeco.javacpp.Pointer$DeallocatorReference r0 = new org.bytedeco.javacpp.Pointer$DeallocatorReference
            r0.<init>(r14, r15)
            r15 = r0
        L3a:
            r14.deallocator = r15
            java.lang.ref.ReferenceQueue<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.referenceQueue
            if (r0 == 0) goto L190
            java.lang.Class<org.bytedeco.javacpp.Pointer$DeallocatorThread> r0 = org.bytedeco.javacpp.Pointer.DeallocatorThread.class
            monitor-enter(r0)
            r1 = 0
            long r3 = org.bytedeco.javacpp.Pointer.maxPhysicalBytes     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L68
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r6 = 0
            if (r5 <= 0) goto L71
            long r3 = physicalBytesInaccurate(r3)     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L57
            goto L72
        L51:
            r14 = move-exception
            goto L18e
        L54:
            r3 = r1
            goto Ldd
        L57:
            r3 = move-exception
            org.bytedeco.javacpp.tools.Logger r4 = org.bytedeco.javacpp.Pointer.logger     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L68
            boolean r5 = r4.isDebugEnabled()     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L68
            if (r5 == 0) goto L6c
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L68
            r4.debug(r3)     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L68
            goto L6c
        L68:
            r3 = move-exception
            r4 = r1
            goto Lcc
        L6c:
            long r3 = physicalBytes()     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L54 java.lang.UnsatisfiedLinkError -> L68
            goto L72
        L71:
            r3 = r1
        L72:
            int r5 = r6 + 1
            int r7 = org.bytedeco.javacpp.Pointer.maxRetries     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            if (r6 >= r7) goto Le4
            long r6 = org.bytedeco.javacpp.Pointer.maxBytes     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            int r8 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r8 <= 0) goto L8d
            long r8 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            long r10 = r15.bytes     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            long r8 = r8 + r10
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 > 0) goto L97
            goto L8d
        L88:
            r5 = move-exception
            r12 = r3
            r3 = r5
            r4 = r12
            goto Lcc
        L8d:
            long r6 = org.bytedeco.javacpp.Pointer.maxPhysicalBytes     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            int r8 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r8 <= 0) goto Le4
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 <= 0) goto Le4
        L97:
            org.bytedeco.javacpp.tools.Logger r6 = org.bytedeco.javacpp.Pointer.logger     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            boolean r7 = r6.isDebugEnabled()     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            if (r7 == 0) goto Lb3
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            r7.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            java.lang.String r8 = "Calling System.gc() and Pointer.trimMemory() in "
            r7.append(r8)     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            r7.append(r14)     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            r6.debug(r7)     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
        Lb3:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            r6 = 100
            java.lang.Thread.sleep(r6)     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            trimMemory()     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            long r6 = org.bytedeco.javacpp.Pointer.maxPhysicalBytes     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 <= 0) goto Lc9
            long r3 = physicalBytes()     // Catch: java.lang.Throwable -> L51 java.lang.UnsatisfiedLinkError -> L88 java.lang.InterruptedException -> Ldd
            goto Lca
        Lc9:
            r3 = r1
        Lca:
            r6 = r5
            goto L72
        Lcc:
            org.bytedeco.javacpp.tools.Logger r6 = org.bytedeco.javacpp.Pointer.logger     // Catch: java.lang.Throwable -> L51
            boolean r7 = r6.isDebugEnabled()     // Catch: java.lang.Throwable -> L51
            if (r7 == 0) goto Ldb
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L51
            r6.debug(r3)     // Catch: java.lang.Throwable -> L51
        Ldb:
            r3 = r4
            goto Le4
        Ldd:
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L51
            r5.interrupt()     // Catch: java.lang.Throwable -> L51
        Le4:
            long r5 = org.bytedeco.javacpp.Pointer.maxBytes     // Catch: java.lang.Throwable -> L51
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 <= 0) goto L133
            long r7 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes     // Catch: java.lang.Throwable -> L51
            long r9 = r15.bytes     // Catch: java.lang.Throwable -> L51
            long r7 = r7 + r9
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 > 0) goto Lf4
            goto L133
        Lf4:
            r14.deallocate()     // Catch: java.lang.Throwable -> L51
            java.lang.OutOfMemoryError r14 = new java.lang.OutOfMemoryError     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r1.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = "Failed to allocate memory within limits: totalBytes ("
            r1.append(r2)     // Catch: java.lang.Throwable -> L51
            long r2 = org.bytedeco.javacpp.Pointer.DeallocatorReference.totalBytes     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = formatBytes(r2)     // Catch: java.lang.Throwable -> L51
            r1.append(r2)     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = " + "
            r1.append(r2)     // Catch: java.lang.Throwable -> L51
            long r2 = r15.bytes     // Catch: java.lang.Throwable -> L51
            java.lang.String r15 = formatBytes(r2)     // Catch: java.lang.Throwable -> L51
            r1.append(r15)     // Catch: java.lang.Throwable -> L51
            java.lang.String r15 = ") > maxBytes ("
            r1.append(r15)     // Catch: java.lang.Throwable -> L51
            java.lang.String r15 = formatBytes(r5)     // Catch: java.lang.Throwable -> L51
            r1.append(r15)     // Catch: java.lang.Throwable -> L51
            java.lang.String r15 = ")"
            r1.append(r15)     // Catch: java.lang.Throwable -> L51
            java.lang.String r15 = r1.toString()     // Catch: java.lang.Throwable -> L51
            r14.<init>(r15)     // Catch: java.lang.Throwable -> L51
            throw r14     // Catch: java.lang.Throwable -> L51
        L133:
            long r5 = org.bytedeco.javacpp.Pointer.maxPhysicalBytes     // Catch: java.lang.Throwable -> L51
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L16d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L13e
            goto L16d
        L13e:
            r14.deallocate()     // Catch: java.lang.Throwable -> L51
            java.lang.OutOfMemoryError r14 = new java.lang.OutOfMemoryError     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r15.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = "Physical memory usage is too high: physicalBytes ("
            r15.append(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = formatBytes(r3)     // Catch: java.lang.Throwable -> L51
            r15.append(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = ") > maxPhysicalBytes ("
            r15.append(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = formatBytes(r5)     // Catch: java.lang.Throwable -> L51
            r15.append(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = ")"
            r15.append(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r15 = r15.toString()     // Catch: java.lang.Throwable -> L51
            r14.<init>(r15)     // Catch: java.lang.Throwable -> L51
            throw r14     // Catch: java.lang.Throwable -> L51
        L16d:
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Pointer.logger     // Catch: java.lang.Throwable -> L51
            boolean r2 = r1.isDebugEnabled()     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L189
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r2.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Registering "
            r2.append(r3)     // Catch: java.lang.Throwable -> L51
            r2.append(r14)     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L51
            r1.debug(r2)     // Catch: java.lang.Throwable -> L51
        L189:
            r15.add()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            goto L190
        L18e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            throw r14
        L190:
            java.util.Iterator r15 = org.bytedeco.javacpp.PointerScope.getScopeIterator()
            if (r15 == 0) goto L1a5
        L196:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L1a5
            java.lang.Object r0 = r15.next()     // Catch: java.lang.IllegalArgumentException -> L196
            org.bytedeco.javacpp.PointerScope r0 = (org.bytedeco.javacpp.PointerScope) r0     // Catch: java.lang.IllegalArgumentException -> L196
            r0.attach(r14)     // Catch: java.lang.IllegalArgumentException -> L196
        L1a5:
            return r14
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            if (r7 != 0) goto Lb
            boolean r6 = r6.isNull()
            return r6
        Lb:
            java.lang.Class r1 = r7.getClass()
            java.lang.Class r2 = r6.getClass()
            r3 = 0
            if (r1 == r2) goto L25
            java.lang.Class r1 = r7.getClass()
            java.lang.Class<org.bytedeco.javacpp.Pointer> r2 = org.bytedeco.javacpp.Pointer.class
            if (r1 == r2) goto L25
            java.lang.Class r1 = r6.getClass()
            if (r1 == r2) goto L25
            return r3
        L25:
            org.bytedeco.javacpp.Pointer r7 = (org.bytedeco.javacpp.Pointer) r7
            long r1 = r6.address
            long r4 = r7.address
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L38
            long r1 = r6.position
            long r6 = r7.position
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 != 0) goto L38
            return r0
        L38:
            return r3
    }

    public <P extends org.bytedeco.javacpp.Pointer> P fill(int r7) {
            r6 = this;
            long r0 = r6.limit
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L2e
            long r4 = r6.position
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto Lf
            goto L2e
        Lf:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "limit < position: ("
            r0.<init>(r1)
            long r1 = r6.limit
            r0.append(r1)
            java.lang.String r1 = " < "
            r0.append(r1)
            long r1 = r6.position
            java.lang.String r6 = ")"
            java.lang.String r6 = F9.k.b(r1, r6, r0)
            r7.<init>(r6)
            throw r7
        L2e:
            int r0 = r6.sizeof()
            long r0 = (long) r0
            long r4 = r6.limit
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L3c
            r2 = 1
            goto L40
        L3c:
            long r2 = r6.position
            long r2 = r4 - r2
        L40:
            long r2 = r2 * r0
            long r4 = r6.position
            long r4 = r4 * r0
            r6.position = r4
            memset(r6, r7, r2)
            long r2 = r6.position
            long r2 = r2 / r0
            r6.position = r2
            return r6
    }

    public <P extends org.bytedeco.javacpp.Pointer> P getPointer() {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.Pointer r2 = r2.getPointer(r0)
            return r2
    }

    public <P extends org.bytedeco.javacpp.Pointer> P getPointer(long r2) {
            r1 = this;
            java.lang.Class r0 = r1.getClass()
            org.bytedeco.javacpp.Pointer r1 = r1.getPointer(r0, r2)
            return r1
    }

    public <P extends org.bytedeco.javacpp.Pointer> P getPointer(java.lang.Class<P> r3) {
            r2 = this;
            r0 = 0
            org.bytedeco.javacpp.Pointer r2 = r2.getPointer(r3, r0)
            return r2
    }

    public <P extends org.bytedeco.javacpp.Pointer> P getPointer(java.lang.Class<P> r7, long r8) {
            r6 = this;
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.ReflectiveOperationException -> L67
            java.lang.reflect.Constructor r7 = r7.getDeclaredConstructor(r0)     // Catch: java.lang.ReflectiveOperationException -> L67
            java.lang.Object[] r0 = new java.lang.Object[]{r6}     // Catch: java.lang.ReflectiveOperationException -> L67
            java.lang.Object r7 = r7.newInstance(r0)     // Catch: java.lang.ReflectiveOperationException -> L67
            org.bytedeco.javacpp.Pointer r7 = (org.bytedeco.javacpp.Pointer) r7     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r6.position     // Catch: java.lang.ReflectiveOperationException -> L67
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L2d
            int r4 = r6.sizeof()     // Catch: java.lang.ReflectiveOperationException -> L67
            long r4 = (long) r4     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r0 * r4
            int r4 = r7.sizeof()     // Catch: java.lang.ReflectiveOperationException -> L67
            long r4 = (long) r4     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r0 / r4
            long r0 = java.lang.Math.max(r2, r0)     // Catch: java.lang.ReflectiveOperationException -> L67
            goto L2e
        L2d:
            r0 = r2
        L2e:
            r7.position = r0     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r6.limit     // Catch: java.lang.ReflectiveOperationException -> L67
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L47
            int r4 = r6.sizeof()     // Catch: java.lang.ReflectiveOperationException -> L67
            long r4 = (long) r4     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r0 * r4
            int r4 = r7.sizeof()     // Catch: java.lang.ReflectiveOperationException -> L67
            long r4 = (long) r4     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r0 / r4
            long r0 = java.lang.Math.max(r2, r0)     // Catch: java.lang.ReflectiveOperationException -> L67
            goto L48
        L47:
            r0 = r2
        L48:
            r7.limit = r0     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r6.capacity     // Catch: java.lang.ReflectiveOperationException -> L67
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L60
            int r6 = r6.sizeof()     // Catch: java.lang.ReflectiveOperationException -> L67
            long r4 = (long) r6     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r0 * r4
            int r6 = r7.sizeof()     // Catch: java.lang.ReflectiveOperationException -> L67
            long r4 = (long) r6     // Catch: java.lang.ReflectiveOperationException -> L67
            long r0 = r0 / r4
            long r2 = java.lang.Math.max(r2, r0)     // Catch: java.lang.ReflectiveOperationException -> L67
        L60:
            r7.capacity = r2     // Catch: java.lang.ReflectiveOperationException -> L67
            org.bytedeco.javacpp.Pointer r6 = r7.offsetAddress(r8)     // Catch: java.lang.ReflectiveOperationException -> L67
            return r6
        L67:
            r6 = move-exception
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            r7.<init>(r6)
            throw r7
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.address
            int r2 = (int) r0
            return r2
    }

    public void init(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.address = r1
            r1 = 0
            r0.position = r1
            r0.limit = r3
            r0.capacity = r3
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 == 0) goto L1d
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 == 0) goto L1d
            org.bytedeco.javacpp.Pointer$NativeDeallocator r2 = new org.bytedeco.javacpp.Pointer$NativeDeallocator
            r3 = r0
            r4 = r5
            r6 = r7
            r2.<init>(r3, r4, r6)
            r3.deallocator(r2)
        L1d:
            return
    }

    public boolean isNull() {
            r4 = this;
            long r0 = r4.address
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    public long limit() {
            r2 = this;
            long r0 = r2.limit
            return r0
    }

    public <P extends org.bytedeco.javacpp.Pointer> P limit(long r1) {
            r0 = this;
            r0.limit = r1
            return r0
    }

    public <P extends org.bytedeco.javacpp.Pointer> P offsetAddress(long r5) {
            r4 = this;
            long r0 = r4.address
            int r2 = r4.sizeof()
            long r2 = (long) r2
            long r2 = r2 * r5
            long r2 = r2 + r0
            r4.address = r2
            long r0 = r4.limit
            long r0 = r0 - r5
            r2 = 0
            long r0 = java.lang.Math.max(r2, r0)
            r4.limit = r0
            long r0 = r4.capacity
            long r0 = r0 - r5
            long r5 = java.lang.Math.max(r2, r0)
            r4.capacity = r5
            return r4
    }

    public int offsetof(java.lang.String r2) {
            r1 = this;
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.Throwable -> Ld
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            if (r1 == r0) goto Ld
            int r1 = org.bytedeco.javacpp.Loader.offsetof(r1, r2)     // Catch: java.lang.Throwable -> Ld
            return r1
        Ld:
            r1 = -1
            return r1
    }

    public long position() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public <P extends org.bytedeco.javacpp.Pointer> P position(long r1) {
            r0 = this;
            r0.position = r1
            return r0
    }

    public <P extends org.bytedeco.javacpp.Pointer> P put(org.bytedeco.javacpp.Pointer r11) {
            r10 = this;
            long r0 = r11.limit
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L2e
            long r4 = r11.position
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto Lf
            goto L2e
        Lf:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "limit < position: ("
            r0.<init>(r1)
            long r1 = r11.limit
            r0.append(r1)
            java.lang.String r1 = " < "
            r0.append(r1)
            long r1 = r11.position
            java.lang.String r11 = ")"
            java.lang.String r11 = F9.k.b(r1, r11, r0)
            r10.<init>(r11)
            throw r10
        L2e:
            int r0 = r10.sizeof()
            int r1 = r11.sizeof()
            long r4 = (long) r1
            long r6 = r11.limit
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 > 0) goto L40
            r1 = 1
            goto L44
        L40:
            long r1 = r11.position
            long r1 = r6 - r1
        L44:
            long r1 = r1 * r4
            long r6 = r10.position
            long r8 = (long) r0
            long r6 = r6 * r8
            r10.position = r6
            long r6 = r11.position
            long r6 = r6 * r4
            r11.position = r6
            memcpy(r10, r11, r1)
            long r0 = r10.position
            long r0 = r0 / r8
            r10.position = r0
            long r0 = r11.position
            long r0 = r0 / r4
            r11.position = r0
            return r10
    }

    public int referenceCount() {
            r0 = this;
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r0.deallocator
            org.bytedeco.javacpp.Pointer$ReferenceCounter r0 = (org.bytedeco.javacpp.Pointer.ReferenceCounter) r0
            if (r0 == 0) goto Lb
            int r0 = r0.count()
            return r0
        Lb:
            r0 = -1
            return r0
    }

    public boolean releaseReference() {
            r3 = this;
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r3.deallocator
            org.bytedeco.javacpp.Pointer$DeallocatorReference r0 = (org.bytedeco.javacpp.Pointer.DeallocatorReference) r0
            if (r0 == 0) goto L1b
            boolean r1 = r0.release()
            if (r1 == 0) goto L1b
            r1 = 0
            r3.deallocator = r1
            r1 = 0
            r3.address = r1
            r0.clear()
            r0.remove()
            r3 = 1
            return r3
        L1b:
            r3 = 0
            return r3
    }

    public <P extends org.bytedeco.javacpp.Pointer> P retainReference() {
            r1 = this;
            org.bytedeco.javacpp.Pointer$Deallocator r0 = r1.deallocator
            org.bytedeco.javacpp.Pointer$ReferenceCounter r0 = (org.bytedeco.javacpp.Pointer.ReferenceCounter) r0
            if (r0 == 0) goto L9
            r0.retain()
        L9:
            return r1
    }

    public void setNull() {
            r2 = this;
            r0 = 0
            r2.address = r0
            return
    }

    public int sizeof() {
            r2 = this;
            java.lang.Class r0 = r2.getClass()
            java.lang.Class<org.bytedeco.javacpp.Pointer> r1 = org.bytedeco.javacpp.Pointer.class
            if (r0 == r1) goto L14
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r1 = org.bytedeco.javacpp.BytePointer.class
            if (r0 != r1) goto Ld
            goto L14
        Ld:
            java.lang.String r0 = "sizeof"
            int r2 = r2.offsetof(r0)
            return r2
        L14:
            r2 = 1
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "[address=0x"
            r0.append(r1)
            long r1 = r3.address
            java.lang.String r1 = java.lang.Long.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = ",position="
            r0.append(r1)
            long r1 = r3.position
            r0.append(r1)
            java.lang.String r1 = ",limit="
            r0.append(r1)
            long r1 = r3.limit
            r0.append(r1)
            java.lang.String r1 = ",capacity="
            r0.append(r1)
            long r1 = r3.capacity
            r0.append(r1)
            java.lang.String r1 = ",deallocator="
            r0.append(r1)
            org.bytedeco.javacpp.Pointer$Deallocator r3 = r3.deallocator
            r0.append(r3)
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public <P extends org.bytedeco.javacpp.Pointer> P zero() {
            r1 = this;
            r0 = 0
            org.bytedeco.javacpp.Pointer r1 = r1.fill(r0)
            return r1
    }
}
