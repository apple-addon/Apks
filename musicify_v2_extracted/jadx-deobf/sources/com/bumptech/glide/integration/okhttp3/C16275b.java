package com.bumptech.glide.integration.okhttp3;

import java.io.InputStream;
import p162Hc.C1937a;
import p183Ic.C2364i;
import p306Oc.C4453j;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;
import p721jk.C19604y;

/* JADX INFO: renamed from: com.bumptech.glide.integration.okhttp3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16275b implements InterfaceC4461r<C4453j, InputStream> {

    /* JADX INFO: renamed from: a */
    public final C19604y f53808a;

    public C16275b(C19604y c19604y) {
        this.f53808a = c19604y;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(C4453j c4453j) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<InputStream> mo6760b(C4453j c4453j, int i10, int i11, C2364i c2364i) {
        C4453j c4453j2 = c4453j;
        return new InterfaceC4461r.a<>(c4453j2, new C1937a(this.f53808a, c4453j2));
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.okhttp3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<C4453j, InputStream> {

        /* JADX INFO: renamed from: b */
        public static volatile C19604y f53809b;

        /* JADX INFO: renamed from: a */
        public final C19604y f53810a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a() {
            this(f53809b);
            if (f53809b == null) {
                synchronized (a.class) {
                    try {
                        if (f53809b == null) {
                            f53809b = new C19604y();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<C4453j, InputStream> mo6762c(C4465v c4465v) {
            return new C16275b(this.f53810a);
        }

        public a(C19604y c19604y) {
            this.f53810a = c19604y;
        }
    }
}
