package p688i6;

import android.graphics.Bitmap;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p292Nj.AbstractC4044C;
import p292Nj.C4087Y;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p708j6.EnumC19317c;
import p762m6.C20579b;
import p762m6.InterfaceC20580c;
import p775n6.C20758g;

/* JADX INFO: renamed from: i6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19098c {

    /* JADX INFO: renamed from: a */
    public final AbstractC4538e f61127a;

    /* JADX INFO: renamed from: b */
    public final AbstractC4044C f61128b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4044C f61129c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4044C f61130d;

    /* JADX INFO: renamed from: e */
    public final C20579b.a f61131e;

    /* JADX INFO: renamed from: f */
    public final EnumC19317c f61132f;

    /* JADX INFO: renamed from: g */
    public final Bitmap.Config f61133g;

    /* JADX INFO: renamed from: h */
    public final boolean f61134h;

    /* JADX INFO: renamed from: i */
    public final EnumC19097b f61135i;

    /* JADX INFO: renamed from: j */
    public final EnumC19097b f61136j;

    /* JADX INFO: renamed from: k */
    public final EnumC19097b f61137k;

    public C19098c() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19098c)) {
            return false;
        }
        C19098c c19098c = (C19098c) obj;
        return C19981l.m26521c(this.f61127a, c19098c.f61127a) && C19981l.m26521c(this.f61128b, c19098c.f61128b) && C19981l.m26521c(this.f61129c, c19098c.f61129c) && C19981l.m26521c(this.f61130d, c19098c.f61130d) && C19981l.m26521c(this.f61131e, c19098c.f61131e) && this.f61132f == c19098c.f61132f && this.f61133g == c19098c.f61133g && this.f61134h == c19098c.f61134h && this.f61135i == c19098c.f61135i && this.f61136j == c19098c.f61136j && this.f61137k == c19098c.f61137k;
    }

    public final int hashCode() {
        int iHashCode = (this.f61130d.hashCode() + ((this.f61129c.hashCode() + ((this.f61128b.hashCode() + (this.f61127a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.f61131e.getClass();
        return this.f61137k.hashCode() + ((this.f61136j.hashCode() + ((this.f61135i.hashCode() + C1364j.m2296b(C1364j.m2296b((this.f61133g.hashCode() + ((this.f61132f.hashCode() + ((C20579b.a.class.hashCode() + iHashCode) * 31)) * 31)) * 31, 31, this.f61134h), 923521, false)) * 31)) * 31);
    }

    public C19098c(int i10) {
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
        C20579b.a aVar = InterfaceC20580c.a.f66762a;
        EnumC19317c enumC19317c = EnumC19317c.AUTOMATIC;
        Bitmap.Config config = C20758g.f67398b;
        EnumC19097b enumC19097b = EnumC19097b.ENABLED;
        this.f61127a = abstractC4538eMo6852z0;
        this.f61128b = executorC7857b;
        this.f61129c = executorC7857b;
        this.f61130d = executorC7857b;
        this.f61131e = aVar;
        this.f61132f = enumC19317c;
        this.f61133g = config;
        this.f61134h = true;
        this.f61135i = enumC19097b;
        this.f61136j = enumC19097b;
        this.f61137k = enumC19097b;
    }
}
