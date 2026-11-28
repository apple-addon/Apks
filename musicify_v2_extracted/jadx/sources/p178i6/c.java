package p178i6;

import F9.j;
import Nj.C;
import Nj.Y;
import Oj.e;
import Uj.q;
import android.graphics.Bitmap;
import kotlin.jvm.internal.l;
import p257m6.b;
import p276n6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f59564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f59565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f59566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f59567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.a f59568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p198j6.c f59569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f59570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f59572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f59573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f59574k;

    public c() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f59564a, cVar.f59564a) && l.c(this.f59565b, cVar.f59565b) && l.c(this.f59566c, cVar.f59566c) && l.c(this.f59567d, cVar.f59567d) && l.c(this.f59568e, cVar.f59568e) && this.f59569f == cVar.f59569f && this.f59570g == cVar.f59570g && this.f59571h == cVar.f59571h && this.f59572i == cVar.f59572i && this.f59573j == cVar.f59573j && this.f59574k == cVar.f59574k;
    }

    public final int hashCode() {
        int iHashCode = (this.f59567d.hashCode() + ((this.f59566c.hashCode() + ((this.f59565b.hashCode() + (this.f59564a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.f59568e.getClass();
        return this.f59574k.hashCode() + ((this.f59573j.hashCode() + ((this.f59572i.hashCode() + j.b(j.b((this.f59570g.hashCode() + ((this.f59569f.hashCode() + ((b.a.class.hashCode() + iHashCode) * 31)) * 31)) * 31, 31, this.f59571h), 923521, false)) * 31)) * 31);
    }

    public c(int i10) {
        Xj.c cVar = Y.f13596a;
        e eVarZ0 = q.f22955a.z0();
        Xj.b bVar = Xj.b.f26480b;
        b.a aVar = m6.c.a.f65111a;
        p198j6.c cVar2 = p198j6.c.AUTOMATIC;
        Bitmap.Config config = g.f65742b;
        b bVar2 = b.ENABLED;
        this.f59564a = eVarZ0;
        this.f59565b = bVar;
        this.f59566c = bVar;
        this.f59567d = bVar;
        this.f59568e = aVar;
        this.f59569f = cVar2;
        this.f59570g = config;
        this.f59571h = true;
        this.f59572i = bVar2;
        this.f59573j = bVar2;
        this.f59574k = bVar2;
    }
}
