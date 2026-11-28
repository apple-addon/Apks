package R4;

import O4.C1808s;
import kotlin.Unit;
import kotlin.jvm.internal.B;
import p042bi.C3148l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f16873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f16874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f16875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f16876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3148l f16877e;

    public /* synthetic */ h(B b10, B b11, m mVar, boolean z10, C3148l c3148l) {
        this.f16873a = b10;
        this.f16874b = b11;
        this.f16875c = mVar;
        this.f16876d = z10;
        this.f16877e = c3148l;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C1808s entry = (C1808s) obj;
        kotlin.jvm.internal.l.g(entry, "entry");
        this.f16873a.f62965a = true;
        this.f16874b.f62965a = true;
        this.f16875c.n(entry, this.f16876d, this.f16877e);
        return Unit.f62964a;
    }
}
