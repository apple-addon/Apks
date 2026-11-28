package p263mc;

import Nj.G;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: mc.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseListWidgetRepository$refreshDataSource$1", f = "BaseListWidgetRepository.kt", l = {93, 96}, m = "invokeSuspend")
public final class C5490i extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f65371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f65372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC5494m f65373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC5494m f65377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f65378h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f65379j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5490i(AbstractC5494m abstractC5494m, boolean z10, int[] iArr, Continuation<? super C5490i> continuation) {
        super(2, continuation);
        this.f65377g = abstractC5494m;
        this.f65378h = z10;
        this.f65379j = iArr;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5490i(this.f65377g, this.f65378h, this.f65379j, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5490i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: Exception -> 0x001e, CancellationException -> 0x008b, TryCatch #2 {CancellationException -> 0x008b, Exception -> 0x001e, blocks: (B:7:0x001a, B:29:0x006b, B:26:0x0053, B:13:0x0028, B:19:0x003a, B:21:0x0041, B:24:0x0048, B:30:0x006d, B:16:0x002f), top: B:37:0x0008 }] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r6.h(r11, r10, r8) == r0) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0068 -> B:29:0x006b). Please report as a decompilation issue!!! */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f65376f
            r2 = 2
            r3 = 1
            mc.m r4 = r10.f65377g
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            int r1 = r10.f65375e
            int r5 = r10.f65374d
            mc.m r6 = r10.f65373c
            int[] r7 = r10.f65372b
            java.util.List r8 = r10.f65371a
            java.util.List r8 = (java.util.List) r8
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            goto L6b
        L1e:
            r10 = move-exception
            goto L7b
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L28:
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            goto L3a
        L2c:
            p020ai.r.b(r11)
            boolean r11 = r10.f65378h     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65376f = r3     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            java.lang.Object r11 = r4.f(r11, r10)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r11 != r0) goto L3a
            goto L6a
        L3a:
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r1 == 0) goto L6d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r1 == 0) goto L48
            goto L6d
        L48:
            int[] r1 = r10.f65379j     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            int r5 = r1.length     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r6 = 0
            r8 = r11
            r7 = r1
            r1 = r5
            r5 = r6
            r6 = r4
        L51:
            if (r5 >= r1) goto L88
            r11 = r7[r5]     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r9 = r8
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65371a = r9     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65372b = r7     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65373c = r6     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65374d = r5     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65375e = r1     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65376f = r2     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            java.lang.Object r11 = r6.h(r11, r10, r8)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r11 != r0) goto L6b
        L6a:
            return r0
        L6b:
            int r5 = r5 + r3
            goto L51
        L6d:
            java.lang.String r10 = r4.d()     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            java.lang.String r11 = "refresh() queryDataSource returned empty/null"
            int r10 = android.util.Log.w(r10, r11)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            Nj.K.c(r10)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            goto L88
        L7b:
            java.lang.String r11 = r4.d()
            java.lang.String r0 = "refreshDataSource failed for widget"
            int r10 = android.util.Log.e(r11, r0, r10)
            Nj.K.c(r10)
        L88:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L8b:
            r10 = move-exception
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p263mc.C5490i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
