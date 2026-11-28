package com.bumptech.glide.integration.okhttp3;

import Ic.i;
import Oc.j;
import Oc.r;
import Oc.s;
import Oc.v;
import java.io.InputStream;
import jk.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements r<j, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52393a;

    public b(y yVar) {
        this.f52393a = yVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(j jVar) {
        return true;
    }

    @Override // Oc.r
    public final r.a<InputStream> b(j jVar, int i10, int i11, i iVar) {
        j jVar2 = jVar;
        return new r.a<>(jVar2, new Hc.a(this.f52393a, jVar2));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<j, InputStream> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static volatile y f52394b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f52395a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a() {
            this(f52394b);
            if (f52394b == null) {
                synchronized (a.class) {
                    try {
                        if (f52394b == null) {
                            f52394b = new y();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // Oc.s
        public final r<j, InputStream> c(v vVar) {
            return new b(this.f52395a);
        }

        public a(y yVar) {
            this.f52395a = yVar;
        }
    }
}
