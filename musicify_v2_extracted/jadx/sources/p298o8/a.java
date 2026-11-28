package p298o8;

import G4.I;
import J3.B;
import J3.C;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: o8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0786a<T> extends a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f67059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T f67060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p298o8.f f67061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f67062e;

        public C0786a(String id2, String positionUUID, T t9, p298o8.f position, String str) {
            l.g(id2, "id");
            l.g(positionUUID, "positionUUID");
            l.g(position, "position");
            this.f67058a = id2;
            this.f67059b = positionUUID;
            this.f67060c = t9;
            this.f67061d = position;
            this.f67062e = str;
        }

        @Override // p298o8.a
        public final a<T> a() {
            return new d(8, this.f67060c, this.f67058a, this.f67062e);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0786a)) {
                return false;
            }
            C0786a c0786a = (C0786a) obj;
            return l.c(this.f67058a, c0786a.f67058a) && l.c(this.f67059b, c0786a.f67059b) && l.c(this.f67060c, c0786a.f67060c) && l.c(this.f67061d, c0786a.f67061d) && l.c(this.f67062e, c0786a.f67062e);
        }

        public final int hashCode() {
            int iA = C.a(this.f67058a.hashCode() * 31, 31, this.f67059b);
            T t9 = this.f67060c;
            int iHashCode = (this.f67061d.hashCode() + ((iA + (t9 == null ? 0 : t9.hashCode())) * 31)) * 31;
            String str = this.f67062e;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Add(id=");
            sb2.append(this.f67058a);
            sb2.append(", positionUUID=");
            sb2.append(this.f67059b);
            sb2.append(", value=");
            sb2.append(this.f67060c);
            sb2.append(", position=");
            sb2.append(this.f67061d);
            sb2.append(", resolvedPositionUUID=");
            return B.a(sb2, this.f67062e, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<d<T>> f67063a;

        public b(List<d<T>> removedOps) {
            l.g(removedOps, "removedOps");
            this.f67063a = removedOps;
        }

        @Override // p298o8.a
        public final a<T> a() {
            return new e(this.f67063a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && l.c(this.f67063a, ((b) obj).f67063a);
        }

        public final int hashCode() {
            return this.f67063a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("AddAll(removedOps="), this.f67063a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f67065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p298o8.f f67066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f67067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f67068e;

        public c(String id2, String newPositionUUID, p298o8.f position, String str, String str2) {
            l.g(id2, "id");
            l.g(newPositionUUID, "newPositionUUID");
            l.g(position, "position");
            this.f67064a = id2;
            this.f67065b = newPositionUUID;
            this.f67066c = position;
            this.f67067d = str;
            this.f67068e = str2;
        }

        @Override // p298o8.a
        public final a<T> a() {
            String str = this.f67068e;
            p298o8.f aVar = str != null ? new o8.f.a(str) : o8.f.b.f67085a;
            String str2 = this.f67067d;
            l.d(str2);
            p298o8.f fVar = this.f67066c;
            return new c(this.f67064a, str2, aVar, this.f67065b, fVar instanceof o8.f.a ? ((o8.f.a) fVar).f67084a : null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f67064a, cVar.f67064a) && l.c(this.f67065b, cVar.f67065b) && l.c(this.f67066c, cVar.f67066c) && l.c(this.f67067d, cVar.f67067d) && l.c(this.f67068e, cVar.f67068e);
        }

        public final int hashCode() {
            int iHashCode = (this.f67066c.hashCode() + C.a(this.f67064a.hashCode() * 31, 31, this.f67065b)) * 31;
            String str = this.f67067d;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f67068e;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Move(id=");
            sb2.append(this.f67064a);
            sb2.append(", newPositionUUID=");
            sb2.append(this.f67065b);
            sb2.append(", position=");
            sb2.append(this.f67066c);
            sb2.append(", previousPositionUUID=");
            sb2.append(this.f67067d);
            sb2.append(", predecessorPositionUUID=");
            return B.a(sb2, this.f67068e, ")");
        }
    }

    public abstract a<T> a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<d<T>> f67073a;

        public e(List<d<T>> removedOps) {
            l.g(removedOps, "removedOps");
            this.f67073a = removedOps;
        }

        @Override // p298o8.a
        public final a<T> a() {
            return new b(this.f67073a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && l.c(this.f67073a, ((e) obj).f67073a);
        }

        public final int hashCode() {
            return this.f67073a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("RemoveAll(removedOps="), this.f67073a, ")");
        }

        public e() {
            this(x.f36258a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f67070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f67071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f67072d;

        public d(String id2, T t9, String str, String str2) {
            l.g(id2, "id");
            this.f67069a = id2;
            this.f67070b = t9;
            this.f67071c = str;
            this.f67072d = str2;
        }

        @Override // p298o8.a
        public final a<T> a() {
            String str = this.f67072d;
            p298o8.f aVar = str != null ? new o8.f.a(str) : o8.f.b.f67085a;
            String str2 = this.f67071c;
            l.d(str2);
            T t9 = this.f67070b;
            l.d(t9);
            return new C0786a(this.f67069a, str2, t9, aVar, this.f67071c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return l.c(this.f67069a, dVar.f67069a) && l.c(this.f67070b, dVar.f67070b) && l.c(this.f67071c, dVar.f67071c) && l.c(this.f67072d, dVar.f67072d);
        }

        public final int hashCode() {
            int iHashCode = this.f67069a.hashCode() * 31;
            T t9 = this.f67070b;
            int iHashCode2 = (iHashCode + (t9 == null ? 0 : t9.hashCode())) * 31;
            String str = this.f67071c;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f67072d;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Remove(id=");
            sb2.append(this.f67069a);
            sb2.append(", value=");
            sb2.append(this.f67070b);
            sb2.append(", previousPositionUUID=");
            sb2.append(this.f67071c);
            sb2.append(", predecessorPositionUUID=");
            return B.a(sb2, this.f67072d, ")");
        }

        public /* synthetic */ d(int i10, Object obj, String str, String str2) {
            this(str, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : str2, (String) null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p064ci.c f67074a;

        public f(p064ci.c entries) {
            l.g(entries, "entries");
            this.f67074a = entries;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && l.c(this.f67074a, ((f) obj).f67074a);
        }

        public final int hashCode() {
            return this.f67074a.hashCode();
        }

        public final String toString() {
            return "SetMetadata(entries=" + this.f67074a + ")";
        }

        @Override // p298o8.a
        public final a<T> a() {
            return this;
        }
    }
}
