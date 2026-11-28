package p311p0;

/* JADX INFO: renamed from: p0.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", l = {369, 159}, m = "invokeSuspend", v = 1)
public final class C5639w extends p150gi.i implements p308oi.p<android.view.textclassifier.TextClassifier, kotlin.coroutines.Continuation<? super p507z1.W>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f67723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p311p0.C5640x f67724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.CharSequence f67725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f67726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.CharSequence f67729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f67730h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p311p0.C5640x f67731j;

    public C5639w(long r1, java.lang.CharSequence r3, kotlin.coroutines.Continuation r4, p311p0.C5640x r5) {
            r0 = this;
            r0.f67729g = r3
            r0.f67730h = r1
            r0.f67731j = r5
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            p0.w r0 = new p0.w
            long r1 = r6.f67730h
            p0.x r5 = r6.f67731j
            java.lang.CharSequence r3 = r6.f67729g
            r4 = r8
            r0.<init>(r1, r3, r4, r5)
            r0.f67728f = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(android.view.textclassifier.TextClassifier r1, kotlin.coroutines.Continuation<? super p507z1.W> r2) {
            r0 = this;
            android.view.textclassifier.TextClassifier r1 = (android.view.textclassifier.TextClassifier) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.w r0 = (p311p0.C5639w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f67727e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            long r0 = r11.f67726d
            p020ai.r.b(r12)
            goto Lbc
        L13:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1b:
            long r0 = r11.f67726d
            java.lang.CharSequence r2 = r11.f67725c
            p0.x r3 = r11.f67724b
            Zj.c r4 = r11.f67723a
            java.lang.Object r11 = r11.f67728f
            android.view.textclassifier.TextSelection r11 = (android.view.textclassifier.TextSelection) r11
            p020ai.r.b(r12)
            goto L8c
        L2b:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f67728f
            r8 = r12
            android.view.textclassifier.TextClassifier r8 = (android.view.textclassifier.TextClassifier) r8
            android.view.textclassifier.TextSelection$Request$Builder r12 = new android.view.textclassifier.TextSelection$Request$Builder
            long r4 = r11.f67730h
            int r1 = p507z1.W.g(r4)
            int r4 = p507z1.W.f(r4)
            java.lang.CharSequence r5 = r11.f67729g
            r12.<init>(r5, r1, r4)
            p0.x r1 = r11.f67731j
            android.os.LocaleList r4 = r1.e()
            android.view.textclassifier.TextSelection$Request$Builder r12 = r12.setDefaultLocales(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 31
            if (r4 < r6) goto L57
            J3.C1331c0.b(r12)
        L57:
            android.view.textclassifier.TextSelection$Request r12 = r12.build()
            android.view.textclassifier.TextSelection r12 = r8.suggestSelection(r12)
            int r7 = r12.getSelectionStartIndex()
            int r9 = r12.getSelectionEndIndex()
            long r9 = Nj.C1727u0.d(r7, r9)
            if (r4 < r6) goto Laa
            android.view.textclassifier.TextClassification r4 = J3.C1333d0.a(r12)
            if (r4 == 0) goto Laa
            r11.f67728f = r12
            Zj.c r4 = r1.f67737e
            r11.f67723a = r4
            r11.f67724b = r1
            r11.f67725c = r5
            r11.f67726d = r9
            r11.f67727e = r3
            java.lang.Object r11 = r4.a(r11)
            if (r11 != r0) goto L88
            goto Lba
        L88:
            r11 = r12
            r3 = r1
            r2 = r5
            r0 = r9
        L8c:
            r12 = 0
            p0.e0 r5 = new p0.e0     // Catch: java.lang.Throwable -> La4
            android.view.textclassifier.TextClassification r11 = J3.C1333d0.a(r11)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Throwable -> La4
            r5.<init>(r2, r0, r11)     // Catch: java.lang.Throwable -> La4
            z0.C0 r11 = r3.f67739g     // Catch: java.lang.Throwable -> La4
            r11.setValue(r5)     // Catch: java.lang.Throwable -> La4
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La4
            r4.b(r12)
            goto Lbc
        La4:
            r0 = move-exception
            r11 = r0
            r4.b(r12)
            throw r11
        Laa:
            r11.f67726d = r9
            r11.f67727e = r2
            p0.x r4 = r11.f67731j
            java.lang.CharSequence r5 = r11.f67729g
            r6 = r9
            r9 = r11
            java.lang.Object r11 = p311p0.C5640x.d(r4, r5, r6, r8, r9)
            if (r11 != r0) goto Lbb
        Lba:
            return r0
        Lbb:
            r0 = r6
        Lbc:
            z1.W r11 = new z1.W
            r11.<init>(r0)
            return r11
    }
}
