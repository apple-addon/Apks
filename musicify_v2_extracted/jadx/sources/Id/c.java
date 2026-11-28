package Id;

import J3.B;
import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.a f7600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qd.a f7601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7602d;

    public c(Context context, Qd.a aVar, Qd.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f7599a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f7600b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f7601c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f7602d = str;
    }

    @Override // Id.h
    public final Context a() {
        return this.f7599a;
    }

    @Override // Id.h
    public final String b() {
        return this.f7602d;
    }

    @Override // Id.h
    public final Qd.a c() {
        return this.f7601c;
    }

    @Override // Id.h
    public final Qd.a d() {
        return this.f7600b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f7599a.equals(hVar.a()) && this.f7600b.equals(hVar.d()) && this.f7601c.equals(hVar.c()) && this.f7602d.equals(hVar.b());
    }

    public final int hashCode() {
        return this.f7602d.hashCode() ^ ((((((this.f7599a.hashCode() ^ 1000003) * 1000003) ^ this.f7600b.hashCode()) * 1000003) ^ this.f7601c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f7599a);
        sb2.append(", wallClock=");
        sb2.append(this.f7600b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f7601c);
        sb2.append(", backendName=");
        return B.a(sb2, this.f7602d, "}");
    }
}
