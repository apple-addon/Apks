package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.foothill.impl.a f57171a;

    public k(com.apple.android.music.foothill.impl.a r1) {
            r0 = this;
            r0.<init>()
            r0.f57171a = r1
            return
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: dispose-VKZWuLQ */
    public final void mo217disposeVKZWuLQ(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-VKZWuLQ */
    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> mo218eraseProvisioningVKZWuLQ(long r1) {
            r0 = this;
            com.apple.android.music.foothill.impl.a r0 = r0.f57171a
            r0.c(r1)
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = new com.apple.mediaservices.amskit.bindings.Expected$Success
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: finishProvisioning-E0BElUM */
    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> mo219finishProvisioningE0BElUM(long r1, byte[] r3, byte[] r4) {
            r0 = this;
            java.lang.String r1 = "ptm"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "tk"
            kotlin.jvm.internal.l.g(r4, r1)
            com.apple.android.music.foothill.impl.a r0 = r0.f57171a
            r0.b(r3, r4)
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = new com.apple.mediaservices.amskit.bindings.Expected$Success
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: request-VKZWuLQ */
    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse> mo220requestVKZWuLQ(long r2) {
            r1 = this;
            com.apple.android.music.foothill.impl.a r1 = r1.f57171a
            S8.a r1 = r1.a(r2)
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = new com.apple.mediaservices.amskit.bindings.Expected$Success
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse r3 = new com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse
            byte[] r0 = r1.f19182a
            byte[] r1 = r1.f19183b
            r3.<init>(r0, r1)
            r2.<init>(r3)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: startProvisioning-4PLdz1A */
    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.StartProvisionResponse> mo221startProvisioning4PLdz1A(long r3, byte[] r5) {
            r2 = this;
            java.lang.String r0 = "spim"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.foothill.impl.a r2 = r2.f57171a
            byte[] r2 = r2.e(r3, r5)
            com.apple.mediaservices.amskit.bindings.Expected$Success r3 = new com.apple.mediaservices.amskit.bindings.Expected$Success
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$StartProvisionResponse r4 = new com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$StartProvisionResponse
            r5 = 0
            r0 = 0
            r4.<init>(r0, r2, r5)
            r3.<init>(r4)
            return r3
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: synchronize-4PLdz1A */
    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.SyncResponse> mo222synchronize4PLdz1A(long r10, byte[] r12) {
            r9 = this;
            java.lang.String r9 = "sim"
            kotlin.jvm.internal.l.g(r12, r9)
            org.bytedeco.javacpp.BytePointer r5 = new org.bytedeco.javacpp.BytePointer
            r5.<init>()
            org.bytedeco.javacpp.IntPointer r6 = new org.bytedeco.javacpp.IntPointer
            r9 = 1
            int[] r0 = new int[]{r9}
            r6.<init>(r0)
            org.bytedeco.javacpp.BytePointer r7 = new org.bytedeco.javacpp.BytePointer
            r7.<init>()
            org.bytedeco.javacpp.IntPointer r8 = new org.bytedeco.javacpp.IntPointer
            int[] r9 = new int[]{r9}
            r8.<init>(r9)
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r4 = r12.length
            r1 = r10
            r3 = r12
            int r9 = r0.ADISynchronize(r1, r3, r4, r5, r6, r7, r8)
            H1.a.n(r9)
            int r9 = r6.get()
            long r9 = (long) r9
            byte[] r9 = Pb.e.f(r5, r9)
            int r10 = r8.get()
            long r10 = (long) r10
            byte[] r10 = Pb.e.f(r7, r10)
            r0.ADIStorageDispose(r5)
            r0.ADIStorageDispose(r7)
            com.apple.mediaservices.amskit.bindings.Expected$Success r11 = new com.apple.mediaservices.amskit.bindings.Expected$Success
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$SyncResponse r12 = new com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$SyncResponse
            r12.<init>(r9, r10)
            r11.<init>(r12)
            return r11
    }
}
