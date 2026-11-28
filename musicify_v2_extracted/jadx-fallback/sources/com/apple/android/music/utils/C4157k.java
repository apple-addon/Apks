package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$sendFile$2", f = "AppUtil.kt", l = {}, m = "invokeSuspend")
public final class C4157k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51327b;

    public C4157k(android.content.Context r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4157k> r3) {
            r0 = this;
            r0.f51326a = r1
            r0.f51327b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.utils.k r2 = new com.apple.android.music.utils.k
            android.content.Context r0 = r1.f51326a
            java.lang.String r1 = r1.f51327b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.k r0 = (com.apple.android.music.utils.C4157k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.SENDTO"
            r4.<init>(r0)
            java.lang.String r0 = "mailto:"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r4.setData(r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.SEND"
            r0.<init>(r1)
            r0.setSelector(r4)
            r4 = 1
            r0.addFlags(r4)
            java.lang.String r4 = "applemusic-android-beta@group.apple.com"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.lang.String r1 = "android.intent.extra.EMAIL"
            r0.putExtra(r1, r4)
            android.content.Context r4 = r3.f51326a
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2132019379(0x7f1408b3, float:1.9677091E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "android.intent.extra.SUBJECT"
            r0.putExtra(r2, r1)
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2132019378(0x7f1408b2, float:1.967709E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "android.intent.extra.TEXT"
            r0.putExtra(r2, r1)
            java.lang.String r3 = r3.f51327b
            if (r3 == 0) goto L90
            int r1 = r3.length()
            if (r1 != 0) goto L5b
            goto L90
        L5b:
            java.io.File r1 = new java.io.File
            r1.<init>(r3)
            java.lang.String r3 = "com.apple.android.music.provider"
            android.net.Uri r3 = androidx.core.content.FileProvider.d(r4, r1, r3)
            java.lang.String r1 = com.apple.android.music.utils.C4153i.f51286b
            java.util.Objects.toString(r3)
            java.lang.String r2 = "android.intent.extra.STREAM"
            r0.putExtra(r2, r3)
            android.content.pm.PackageManager r3 = r4.getPackageManager()
            android.content.ComponentName r3 = r0.resolveActivity(r3)
            if (r3 == 0) goto L84
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
            r3 = 33
            r4.startActivityForResult(r0, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L84:
            java.lang.String r3 = "Can't resolve package manager"
            int r3 = android.util.Log.e(r1, r3)
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r3)
            return r4
        L90:
            java.lang.String r3 = com.apple.android.music.utils.C4153i.f51286b
            java.lang.String r4 = "zipFilePath is empty."
            int r3 = android.util.Log.e(r3, r4)
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r3)
            return r4
    }
}
