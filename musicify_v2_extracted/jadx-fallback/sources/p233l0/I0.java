package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 implements p508z2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p233l0.K0 f63053a;

    public I0(p233l0.K0 r1) {
            r0 = this;
            r0.<init>()
            r0.f63053a = r1
            return
    }

    @Override // p508z2.c
    public final boolean a(p508z2.d r5, int r6, android.os.Bundle r7) {
            r4 = this;
            r6 = r6 & 1
            r0 = 0
            l0.K0 r4 = r4.f63053a
            if (r6 == 0) goto L33
            z2.d$a r6 = r5.f86432a     // Catch: java.lang.Exception -> L2b
            android.view.inputmethod.InputContentInfo r6 = r6.f86433a     // Catch: java.lang.Exception -> L2b
            r6.requestPermission()     // Catch: java.lang.Exception -> L2b
            z2.d$a r6 = r5.f86432a
            android.view.inputmethod.InputContentInfo r6 = r6.f86433a
            java.lang.String r1 = "null cannot be cast to non-null type android.os.Parcelable"
            kotlin.jvm.internal.l.e(r6, r1)
            if (r7 != 0) goto L1f
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto L25
        L1f:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>(r7)
            r7 = r1
        L25:
            java.lang.String r1 = "EXTRA_INPUT_CONTENT_INFO"
            r7.putParcelable(r1, r6)
            goto L33
        L2b:
            r5 = move-exception
            r5.toString()
            r4.getClass()
            return r0
        L33:
            l0.i$c r4 = r4.f63054a
            android.content.ClipData r6 = new android.content.ClipData
            z2.d$a r1 = r5.f86432a
            android.view.inputmethod.InputContentInfo r1 = r1.f86433a
            android.content.ClipDescription r1 = r1.getDescription()
            android.content.ClipData$Item r2 = new android.content.ClipData$Item
            z2.d$a r5 = r5.f86432a
            android.view.inputmethod.InputContentInfo r3 = r5.f86433a
            android.net.Uri r3 = r3.getContentUri()
            r2.<init>(r3)
            r6.<init>(r1, r2)
            android.view.inputmethod.InputContentInfo r6 = r5.f86433a
            r6.getDescription()
            android.view.inputmethod.InputContentInfo r5 = r5.f86433a
            r5.getLinkUri()
            if (r7 != 0) goto L5d
            android.os.Bundle r5 = android.os.Bundle.EMPTY
        L5d:
            M.a r4 = r4.f63266e
            if (r4 != 0) goto L62
            return r0
        L62:
            r4.a()
            r4 = 0
            throw r4
    }
}
