package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class SynchronousBagPolicy extends Pointer {
    public static final int Immutable = 0;
    public static final int NetworkAndPersistence = 3;
    public static final int NetworkOnly = 2;
    public static final int OpportunisticallyMutable = 1;
    public static final int PersistenceOnly = 1;

    /* JADX INFO: compiled from: MusicApp */
    @NoOffset
    public static class ExpiredDataPermission extends Pointer {

        /* JADX INFO: compiled from: MusicApp */
        public static class Hasher extends Pointer {
            static {
                Loader.load();
            }

            public Hasher() {
                super((Pointer) null);
                allocate();
            }

            private native void allocate();

            private native void allocateArray(long j10);

            @Cast({"size_t"})
            @Name({"operator ()"})
            public native long apply(@ByRef @Const ExpiredDataPermission expiredDataPermission);

            public Hasher(long j10) {
                super((Pointer) null);
                allocateArray(j10);
            }

            @Override // org.bytedeco.javacpp.Pointer
            public Hasher getPointer(long j10) {
                return (Hasher) new Hasher(this).offsetAddress(j10);
            }

            @Override // org.bytedeco.javacpp.Pointer
            public Hasher position(long j10) {
                return (Hasher) super.position(j10);
            }

            public Hasher(Pointer pointer) {
                super(pointer);
            }
        }

        static {
            Loader.load();
        }

        public ExpiredDataPermission(Pointer pointer) {
            super(pointer);
        }

        @ByVal
        public static native ExpiredDataPermission notPermitted();

        @ByVal
        public static native ExpiredDataPermission permitted();

        @ByVal
        public static native ExpiredDataPermission permittedWithMaxExpirationDuration(@ByVal Chrono.Seconds seconds);

        @Cast({"bool"})
        @Name({"operator =="})
        public native boolean equals(@ByRef @Const ExpiredDataPermission expiredDataPermission);

        @Cast({"bool"})
        public native boolean getIsExpiredDataPermitted();

        @Optional
        public native Chrono.Seconds getMaxExpirationDuration();

        @Cast({"std::size_t"})
        public native long hash();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Hasher extends Pointer {
        static {
            Loader.load();
        }

        public Hasher() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        @Cast({"size_t"})
        @Name({"operator ()"})
        public native long apply(@ByRef @Const SynchronousBagPolicy synchronousBagPolicy);

        public Hasher(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Hasher getPointer(long j10) {
            return (Hasher) new Hasher(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Hasher position(long j10) {
            return (Hasher) super.position(j10);
        }

        public Hasher(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }

    public SynchronousBagPolicy() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const SynchronousBagPolicy synchronousBagPolicy);

    @ByRef
    public native ExpiredDataPermission expiredDataPermission();

    public native SynchronousBagPolicy expiredDataPermission(ExpiredDataPermission expiredDataPermission);

    @Cast({"AMSCore::SynchronousBagPolicy::Mutability"})
    public native int mutability();

    public native SynchronousBagPolicy mutability(int i10);

    @Cast({"AMSCore::SynchronousBagPolicy::PermittedDataOrigin"})
    public native int permittedDataOrigin();

    public native SynchronousBagPolicy permittedDataOrigin(int i10);

    public SynchronousBagPolicy(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SynchronousBagPolicy getPointer(long j10) {
        return (SynchronousBagPolicy) new SynchronousBagPolicy(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SynchronousBagPolicy position(long j10) {
        return (SynchronousBagPolicy) super.position(j10);
    }

    public SynchronousBagPolicy(Pointer pointer) {
        super(pointer);
    }
}
