package p541a2;

import p519Z1.C8047f;
import p519Z1.InterfaceC8046e;
import p573c2.C10111e;
import p573c2.C10114h;

/* JADX INFO: renamed from: a2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8385h implements InterfaceC8382e, InterfaceC8046e {

    /* JADX INFO: renamed from: a */
    public final C8047f f29141a;

    /* JADX INFO: renamed from: b */
    public int f29142b;

    /* JADX INFO: renamed from: c */
    public C10114h f29143c;

    /* JADX INFO: renamed from: d */
    public int f29144d = -1;

    /* JADX INFO: renamed from: e */
    public int f29145e = -1;

    /* JADX INFO: renamed from: f */
    public float f29146f = 0.0f;

    /* JADX INFO: renamed from: g */
    public String f29147g;

    public C8385h(C8047f c8047f) {
        this.f29141a = c8047f;
    }

    @Override // p519Z1.InterfaceC8046e
    /* JADX INFO: renamed from: a */
    public final void mo10565a(C10111e c10111e) {
        if (c10111e instanceof C10114h) {
            this.f29143c = (C10114h) c10111e;
        } else {
            this.f29143c = null;
        }
    }

    @Override // p541a2.InterfaceC8382e, p519Z1.InterfaceC8046e
    public final void apply() {
        this.f29143c.m14572a0(this.f29142b);
        int i10 = this.f29144d;
        if (i10 != -1) {
            C10114h c10114h = this.f29143c;
            if (i10 <= -1) {
                c10114h.getClass();
                return;
            }
            c10114h.f37105v0 = -1.0f;
            c10114h.f37106w0 = i10;
            c10114h.f37107x0 = -1;
            return;
        }
        int i11 = this.f29145e;
        if (i11 != -1) {
            C10114h c10114h2 = this.f29143c;
            if (i11 <= -1) {
                c10114h2.getClass();
                return;
            }
            c10114h2.f37105v0 = -1.0f;
            c10114h2.f37106w0 = -1;
            c10114h2.f37107x0 = i11;
            return;
        }
        C10114h c10114h3 = this.f29143c;
        float f10 = this.f29146f;
        if (f10 <= -1.0f) {
            c10114h3.getClass();
            return;
        }
        c10114h3.f37105v0 = f10;
        c10114h3.f37106w0 = -1;
        c10114h3.f37107x0 = -1;
    }

    @Override // p519Z1.InterfaceC8046e
    /* JADX INFO: renamed from: b */
    public final C10111e mo10566b() {
        if (this.f29143c == null) {
            this.f29143c = new C10114h();
        }
        return this.f29143c;
    }

    @Override // p519Z1.InterfaceC8046e
    /* JADX INFO: renamed from: c */
    public final InterfaceC8382e mo10567c() {
        return null;
    }

    @Override // p519Z1.InterfaceC8046e
    public final Object getKey() {
        return this.f29147g;
    }
}
