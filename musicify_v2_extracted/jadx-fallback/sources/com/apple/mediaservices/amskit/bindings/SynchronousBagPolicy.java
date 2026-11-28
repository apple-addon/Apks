package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class SynchronousBagPolicy extends org.bytedeco.javacpp.Pointer {
    public static final int Immutable = 0;
    public static final int NetworkAndPersistence = 3;
    public static final int NetworkOnly = 2;
    public static final int OpportunisticallyMutable = 1;
    public static final int PersistenceOnly = 1;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.NoOffset
    public static class ExpiredDataPermission extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        public static class Hasher extends org.bytedeco.javacpp.Pointer {
            static {
                    com.apple.mediaservices.amskit.bindings.Loader.load()
                    return
            }

            public Hasher() {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    r1.allocate()
                    return
            }

            public Hasher(long r2) {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    r1.allocateArray(r2)
                    return
            }

            public Hasher(org.bytedeco.javacpp.Pointer r1) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            private native void allocate();

            private native void allocateArray(long r1);

            @org.bytedeco.javacpp.annotation.Cast({"size_t"})
            @org.bytedeco.javacpp.annotation.Name({"operator ()"})
            public native long apply(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission r1);

            @Override // org.bytedeco.javacpp.Pointer
            public com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.Hasher getPointer(long r2) {
                    r1 = this;
                    com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission$Hasher r0 = new com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission$Hasher
                    r0.<init>(r1)
                    org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                    com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission$Hasher r1 = (com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.Hasher) r1
                    return r1
            }

            @Override // org.bytedeco.javacpp.Pointer
            public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission$Hasher r0 = r0.getPointer(r1)
                    return r0
            }

            @Override // org.bytedeco.javacpp.Pointer
            public com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.Hasher position(long r1) {
                    r0 = this;
                    org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                    com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission$Hasher r0 = (com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.Hasher) r0
                    return r0
            }

            @Override // org.bytedeco.javacpp.Pointer
            public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission$Hasher r0 = r0.position(r1)
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public ExpiredDataPermission(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission notPermitted();

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission permitted();

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission permittedWithMaxExpirationDuration(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Seconds r0);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        @org.bytedeco.javacpp.annotation.Name({"operator =="})
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean getIsExpiredDataPermitted();

        @org.bytedeco.javacpp.annotation.Optional
        public native com.apple.mediaservices.amskit.bindings.Chrono.Seconds getMaxExpirationDuration();

        @org.bytedeco.javacpp.annotation.Cast({"std::size_t"})
        public native long hash();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Hasher extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Hasher() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public Hasher(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public Hasher(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @org.bytedeco.javacpp.annotation.Cast({"size_t"})
        @org.bytedeco.javacpp.annotation.Name({"operator ()"})
        public native long apply(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.Hasher getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$Hasher r0 = new com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$Hasher
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$Hasher r1 = (com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.Hasher) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$Hasher r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.Hasher position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$Hasher r0 = (com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.Hasher) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$Hasher r0 = r0.position(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public SynchronousBagPolicy() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public SynchronousBagPolicy(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public SynchronousBagPolicy(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission expiredDataPermission();

    public native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy expiredDataPermission(com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r0 = new com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r1 = (com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r0 = r0.getPointer(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::SynchronousBagPolicy::Mutability"})
    public native int mutability();

    public native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy mutability(int r1);

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::SynchronousBagPolicy::PermittedDataOrigin"})
    public native int permittedDataOrigin();

    public native com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy permittedDataOrigin(int r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r0 = (com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r0 = r0.position(r1)
            return r0
    }
}
