package p628f;

import kotlin.jvm.internal.AbstractC19983n;
import p138G8.C1599t;
import p457W.C7288G;
import p661h.AbstractC18836e;
import p661h.C18839h;
import p681i.C19025e;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: f.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18343b extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18342a<Object> f58961a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18836e f58962b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f58963c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19025e f58964d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0 f58965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18343b(C18342a c18342a, AbstractC18836e abstractC18836e, String str, C19025e c19025e, InterfaceC25623t0 interfaceC25623t0) {
        super(1);
        this.f58961a = c18342a;
        this.f58962b = abstractC18836e;
        this.f58963c = str;
        this.f58964d = c19025e;
        this.f58965e = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        C1599t c1599t = new C1599t(this.f58965e, 7);
        C18839h c18839hM25083d = this.f58962b.m25083d(this.f58963c, this.f58964d, c1599t);
        C18342a<Object> c18342a = this.f58961a;
        c18342a.f58960a = c18839hM25083d;
        return new C7288G(c18342a, 1);
    }
}
