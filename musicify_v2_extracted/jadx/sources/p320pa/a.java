package p320pa;

import J3.C;
import java.util.UUID;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f68196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UUID f68199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f68200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f68202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f68203i;

    public a(String str, String str2, String str3, String str4, UUID uuid, String str5, String modelId, String str6, String str7) {
        l.g(modelId, "modelId");
        this.f68195a = str;
        this.f68196b = str2;
        this.f68197c = str3;
        this.f68198d = str4;
        this.f68199e = uuid;
        this.f68200f = str5;
        this.f68201g = modelId;
        this.f68202h = str6;
        this.f68203i = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f68195a, aVar.f68195a) && l.c(this.f68196b, aVar.f68196b) && l.c(this.f68197c, aVar.f68197c) && l.c(this.f68198d, aVar.f68198d) && l.c(this.f68199e, aVar.f68199e) && l.c(this.f68200f, aVar.f68200f) && l.c(this.f68201g, aVar.f68201g) && l.c(this.f68202h, aVar.f68202h) && l.c(this.f68203i, aVar.f68203i);
    }

    public final int hashCode() {
        return this.f68203i.hashCode() + C.a(C.a(C.a((this.f68199e.hashCode() + C.a(C.a(C.a(this.f68195a.hashCode() * 31, 31, this.f68196b), 31, this.f68197c), 31, this.f68198d)) * 31, 31, this.f68200f), 31, this.f68201g), 31, this.f68202h);
    }

    public final String toString() {
        return this.f68195a + ", " + this.f68196b + ", " + this.f68197c + ", " + this.f68198d + ", " + this.f68199e + ", " + this.f68200f + ", " + this.f68201g + " " + this.f68202h + " " + this.f68203i;
    }
}
