package p780nd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.InterfaceC16309m;
import java.io.IOException;
import java.io.Serializable;
import p715jd.C19501e;
import p736kd.AbstractC19916b;

/* JADX INFO: renamed from: nd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20801e implements InterfaceC16309m, Serializable {

    /* JADX INFO: renamed from: h */
    public static final C19501e f67529h = new C19501e(" ");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final a f67530a;

    /* JADX INFO: renamed from: b */
    public final C20800d f67531b;

    /* JADX INFO: renamed from: c */
    public final C19501e f67532c;

    /* JADX INFO: renamed from: d */
    public final boolean f67533d;

    /* JADX INFO: renamed from: e */
    public transient int f67534e;

    /* JADX INFO: renamed from: f */
    public final C20803g f67535f;

    /* JADX INFO: renamed from: g */
    public final String f67536g;

    /* JADX INFO: renamed from: nd.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public static final a f67537a = new a();
    }

    /* JADX INFO: renamed from: nd.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {
    }

    public C20801e() {
        this.f67530a = a.f67537a;
        this.f67531b = C20800d.f67525d;
        this.f67533d = true;
        this.f67532c = f67529h;
        this.f67535f = InterfaceC16309m.f53893u;
        this.f67536g = " : ";
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: a */
    public final void mo20146a(AbstractC19916b abstractC19916b) throws IOException {
        this.f67535f.getClass();
        abstractC19916b.mo621G(',');
        this.f67530a.getClass();
        abstractC19916b.mo621G(' ');
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: b */
    public final void mo20147b(AbstractC19916b abstractC19916b) throws IOException {
        C19501e c19501e = this.f67532c;
        if (c19501e != null) {
            abstractC19916b.mo623S(c19501e);
        }
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: c */
    public final void mo20148c(AbstractC16302f abstractC16302f) throws IOException {
        this.f67531b.m27382a(abstractC16302f, this.f67534e);
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: d */
    public final void mo20149d(AbstractC19916b abstractC19916b) throws IOException {
        abstractC19916b.mo621G('{');
        this.f67531b.getClass();
        this.f67534e++;
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: e */
    public final void mo20150e(AbstractC19916b abstractC19916b) throws IOException {
        this.f67535f.getClass();
        abstractC19916b.mo621G(',');
        this.f67531b.m27382a(abstractC19916b, this.f67534e);
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: f */
    public final void mo20151f(AbstractC19916b abstractC19916b, int i10) throws IOException {
        C20800d c20800d = this.f67531b;
        c20800d.getClass();
        int i11 = this.f67534e - 1;
        this.f67534e = i11;
        if (i10 > 0) {
            c20800d.m27382a(abstractC19916b, i11);
        } else {
            abstractC19916b.mo621G(' ');
        }
        abstractC19916b.mo621G('}');
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: g */
    public final void mo20152g(AbstractC19916b abstractC19916b) throws IOException {
        this.f67530a.getClass();
        abstractC19916b.mo621G(' ');
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: h */
    public final void mo20153h(AbstractC19916b abstractC19916b, int i10) throws IOException {
        this.f67530a.getClass();
        if (i10 > 0) {
            abstractC19916b.mo621G(' ');
        } else {
            abstractC19916b.mo621G(' ');
        }
        abstractC19916b.mo621G(']');
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: i */
    public final void mo20154i(AbstractC19916b abstractC19916b) throws IOException {
        this.f67530a.getClass();
        abstractC19916b.mo621G('[');
    }

    @Override // com.fasterxml.jackson.core.InterfaceC16309m
    /* JADX INFO: renamed from: j */
    public final void mo20155j(AbstractC19916b abstractC19916b) throws IOException {
        if (this.f67533d) {
            abstractC19916b.mo622L(this.f67536g);
        } else {
            this.f67535f.getClass();
            abstractC19916b.mo621G(':');
        }
    }

    public C20801e(C20801e c20801e) {
        C19501e c19501e = c20801e.f67532c;
        this.f67530a = a.f67537a;
        this.f67531b = C20800d.f67525d;
        this.f67533d = true;
        this.f67530a = c20801e.f67530a;
        this.f67531b = c20801e.f67531b;
        this.f67533d = c20801e.f67533d;
        this.f67534e = c20801e.f67534e;
        this.f67535f = c20801e.f67535f;
        this.f67536g = c20801e.f67536g;
        this.f67532c = c19501e;
    }
}
