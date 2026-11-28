package p821q;

import p806p.InterfaceC21293f;

/* JADX INFO: renamed from: q.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21725w extends AbstractViewOnTouchListenerC21681I {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C21726x.e f70574k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C21726x f70575l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21725w(C21726x c21726x, C21726x c21726x2, C21726x.e eVar) {
        super(c21726x2);
        this.f70575l = c21726x;
        this.f70574k = eVar;
    }

    @Override // p821q.AbstractViewOnTouchListenerC21681I
    /* JADX INFO: renamed from: b */
    public final InterfaceC21293f mo11201b() {
        return this.f70574k;
    }

    @Override // p821q.AbstractViewOnTouchListenerC21681I
    /* JADX INFO: renamed from: c */
    public final boolean mo11202c() {
        C21726x c21726x = this.f70575l;
        if (c21726x.getInternalPopup().mo28432b()) {
            return true;
        }
        c21726x.f70582f.mo28440k(c21726x.getTextDirection(), c21726x.getTextAlignment());
        return true;
    }
}
