package p793o8;

import bi.C10085x;
import ci.C10360c;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: o8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21129a<T> {

    /* JADX INFO: renamed from: o8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC21129a<T> {

        /* JADX INFO: renamed from: a */
        public final String f68732a;

        /* JADX INFO: renamed from: b */
        public final String f68733b;

        /* JADX INFO: renamed from: c */
        public final T f68734c;

        /* JADX INFO: renamed from: d */
        public final AbstractC21134f f68735d;

        /* JADX INFO: renamed from: e */
        public final String f68736e;

        public a(String id2, String positionUUID, T t9, AbstractC21134f position, String str) {
            C19981l.m26525g(id2, "id");
            C19981l.m26525g(positionUUID, "positionUUID");
            C19981l.m26525g(position, "position");
            this.f68732a = id2;
            this.f68733b = positionUUID;
            this.f68734c = t9;
            this.f68735d = position;
            this.f68736e = str;
        }

        @Override // p793o8.AbstractC21129a
        /* JADX INFO: renamed from: a */
        public final AbstractC21129a<T> mo27835a() {
            return new d(8, this.f68734c, this.f68732a, this.f68736e);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f68732a, aVar.f68732a) && C19981l.m26521c(this.f68733b, aVar.f68733b) && C19981l.m26521c(this.f68734c, aVar.f68734c) && C19981l.m26521c(this.f68735d, aVar.f68735d) && C19981l.m26521c(this.f68736e, aVar.f68736e);
        }

        public final int hashCode() {
            int iM3853a = C2448C.m3853a(this.f68732a.hashCode() * 31, 31, this.f68733b);
            T t9 = this.f68734c;
            int iHashCode = (this.f68735d.hashCode() + ((iM3853a + (t9 == null ? 0 : t9.hashCode())) * 31)) * 31;
            String str = this.f68736e;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Add(id=");
            sb2.append(this.f68732a);
            sb2.append(", positionUUID=");
            sb2.append(this.f68733b);
            sb2.append(", value=");
            sb2.append(this.f68734c);
            sb2.append(", position=");
            sb2.append(this.f68735d);
            sb2.append(", resolvedPositionUUID=");
            return C2446B.m3847a(sb2, this.f68736e, ")");
        }
    }

    /* JADX INFO: renamed from: o8.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC21129a<T> {

        /* JADX INFO: renamed from: a */
        public final List<d<T>> f68737a;

        public b(List<d<T>> removedOps) {
            C19981l.m26525g(removedOps, "removedOps");
            this.f68737a = removedOps;
        }

        @Override // p793o8.AbstractC21129a
        /* JADX INFO: renamed from: a */
        public final AbstractC21129a<T> mo27835a() {
            return new e(this.f68737a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f68737a, ((b) obj).f68737a);
        }

        public final int hashCode() {
            return this.f68737a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("AddAll(removedOps="), this.f68737a, ")");
        }
    }

    /* JADX INFO: renamed from: o8.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AbstractC21129a<T> {

        /* JADX INFO: renamed from: a */
        public final String f68738a;

        /* JADX INFO: renamed from: b */
        public final String f68739b;

        /* JADX INFO: renamed from: c */
        public final AbstractC21134f f68740c;

        /* JADX INFO: renamed from: d */
        public final String f68741d;

        /* JADX INFO: renamed from: e */
        public final String f68742e;

        public c(String id2, String newPositionUUID, AbstractC21134f position, String str, String str2) {
            C19981l.m26525g(id2, "id");
            C19981l.m26525g(newPositionUUID, "newPositionUUID");
            C19981l.m26525g(position, "position");
            this.f68738a = id2;
            this.f68739b = newPositionUUID;
            this.f68740c = position;
            this.f68741d = str;
            this.f68742e = str2;
        }

        @Override // p793o8.AbstractC21129a
        /* JADX INFO: renamed from: a */
        public final AbstractC21129a<T> mo27835a() {
            String str = this.f68742e;
            AbstractC21134f aVar = str != null ? new AbstractC21134f.a(str) : AbstractC21134f.b.f68759a;
            String str2 = this.f68741d;
            C19981l.m26522d(str2);
            AbstractC21134f abstractC21134f = this.f68740c;
            return new c(this.f68738a, str2, aVar, this.f68739b, abstractC21134f instanceof AbstractC21134f.a ? ((AbstractC21134f.a) abstractC21134f).f68758a : null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f68738a, cVar.f68738a) && C19981l.m26521c(this.f68739b, cVar.f68739b) && C19981l.m26521c(this.f68740c, cVar.f68740c) && C19981l.m26521c(this.f68741d, cVar.f68741d) && C19981l.m26521c(this.f68742e, cVar.f68742e);
        }

        public final int hashCode() {
            int iHashCode = (this.f68740c.hashCode() + C2448C.m3853a(this.f68738a.hashCode() * 31, 31, this.f68739b)) * 31;
            String str = this.f68741d;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f68742e;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Move(id=");
            sb2.append(this.f68738a);
            sb2.append(", newPositionUUID=");
            sb2.append(this.f68739b);
            sb2.append(", position=");
            sb2.append(this.f68740c);
            sb2.append(", previousPositionUUID=");
            sb2.append(this.f68741d);
            sb2.append(", predecessorPositionUUID=");
            return C2446B.m3847a(sb2, this.f68742e, ")");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC21129a<T> mo27835a();

    /* JADX INFO: renamed from: o8.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends AbstractC21129a<T> {

        /* JADX INFO: renamed from: a */
        public final List<d<T>> f68747a;

        public e(List<d<T>> removedOps) {
            C19981l.m26525g(removedOps, "removedOps");
            this.f68747a = removedOps;
        }

        @Override // p793o8.AbstractC21129a
        /* JADX INFO: renamed from: a */
        public final AbstractC21129a<T> mo27835a() {
            return new b(this.f68747a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && C19981l.m26521c(this.f68747a, ((e) obj).f68747a);
        }

        public final int hashCode() {
            return this.f68747a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("RemoveAll(removedOps="), this.f68747a, ")");
        }

        public e() {
            this(C10085x.f36819a);
        }
    }

    /* JADX INFO: renamed from: o8.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AbstractC21129a<T> {

        /* JADX INFO: renamed from: a */
        public final String f68743a;

        /* JADX INFO: renamed from: b */
        public final T f68744b;

        /* JADX INFO: renamed from: c */
        public final String f68745c;

        /* JADX INFO: renamed from: d */
        public final String f68746d;

        public d(String id2, T t9, String str, String str2) {
            C19981l.m26525g(id2, "id");
            this.f68743a = id2;
            this.f68744b = t9;
            this.f68745c = str;
            this.f68746d = str2;
        }

        @Override // p793o8.AbstractC21129a
        /* JADX INFO: renamed from: a */
        public final AbstractC21129a<T> mo27835a() {
            String str = this.f68746d;
            AbstractC21134f aVar = str != null ? new AbstractC21134f.a(str) : AbstractC21134f.b.f68759a;
            String str2 = this.f68745c;
            C19981l.m26522d(str2);
            T t9 = this.f68744b;
            C19981l.m26522d(t9);
            return new a(this.f68743a, str2, t9, aVar, this.f68745c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C19981l.m26521c(this.f68743a, dVar.f68743a) && C19981l.m26521c(this.f68744b, dVar.f68744b) && C19981l.m26521c(this.f68745c, dVar.f68745c) && C19981l.m26521c(this.f68746d, dVar.f68746d);
        }

        public final int hashCode() {
            int iHashCode = this.f68743a.hashCode() * 31;
            T t9 = this.f68744b;
            int iHashCode2 = (iHashCode + (t9 == null ? 0 : t9.hashCode())) * 31;
            String str = this.f68745c;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f68746d;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Remove(id=");
            sb2.append(this.f68743a);
            sb2.append(", value=");
            sb2.append(this.f68744b);
            sb2.append(", previousPositionUUID=");
            sb2.append(this.f68745c);
            sb2.append(", predecessorPositionUUID=");
            return C2446B.m3847a(sb2, this.f68746d, ")");
        }

        public /* synthetic */ d(int i10, Object obj, String str, String str2) {
            this(str, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : str2, (String) null);
        }
    }

    /* JADX INFO: renamed from: o8.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends AbstractC21129a<T> {

        /* JADX INFO: renamed from: a */
        public final C10360c f68748a;

        public f(C10360c entries) {
            C19981l.m26525g(entries, "entries");
            this.f68748a = entries;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && C19981l.m26521c(this.f68748a, ((f) obj).f68748a);
        }

        public final int hashCode() {
            return this.f68748a.hashCode();
        }

        public final String toString() {
            return "SetMetadata(entries=" + this.f68748a + ")";
        }

        @Override // p793o8.AbstractC21129a
        /* JADX INFO: renamed from: a */
        public final AbstractC21129a<T> mo27835a() {
            return this;
        }
    }
}
