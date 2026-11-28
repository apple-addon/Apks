package p330q;

import p310p.f;

/* JADX INFO: renamed from: q.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5743w extends I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C5744x.e f68879k;
    public final /* synthetic */ C5744x l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5743w(C5744x c5744x, C5744x c5744x2, C5744x.e eVar) {
        super(c5744x2);
        this.l = c5744x;
        this.f68879k = eVar;
    }

    @Override // p330q.I
    public final f b() {
        return this.f68879k;
    }

    @Override // p330q.I
    public final boolean c() {
        C5744x c5744x = this.l;
        if (c5744x.getInternalPopup().b()) {
            return true;
        }
        c5744x.f68886f.k(c5744x.getTextDirection(), c5744x.getTextAlignment());
        return true;
    }
}
