package p361R4;

import bi.C10073l;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p298O4.C4386s;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5011h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19960B f17087a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19960B f17088b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5016m f17089c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f17090d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C10073l f17091e;

    public /* synthetic */ C5011h(C19960B c19960b, C19960B c19960b2, C5016m c5016m, boolean z10, C10073l c10073l) {
        this.f17087a = c19960b;
        this.f17088b = c19960b2;
        this.f17089c = c5016m;
        this.f17090d = z10;
        this.f17091e = c10073l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C4386s entry = (C4386s) obj;
        C19981l.m26525g(entry, "entry");
        this.f17087a.f64583a = true;
        this.f17088b.f64583a = true;
        this.f17089c.m7315n(entry, this.f17090d, this.f17091e);
        return Unit.f64582a;
    }
}
