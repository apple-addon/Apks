package p459wd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import p264md.a;
import p303od.c;
import p440vd.b;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f82322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f82323b;

    public l(b bVar, c cVar) {
        this.f82322a = bVar;
        this.f82323b = cVar;
    }

    @Override // p440vd.d
    public String b() {
        return null;
    }

    @Override // p440vd.d
    public final a e(f fVar, a aVar) throws IOException {
        if (aVar.f65461c == null) {
            Object obj = aVar.f65459a;
            Class<?> cls = aVar.f65460b;
            b bVar = this.f82322a;
            aVar.f65461c = cls == null ? bVar.a(obj) : bVar.b(cls, obj);
        }
        fVar.getClass();
        Object obj2 = aVar.f65461c;
        String strValueOf = obj2 instanceof String ? (String) obj2 : String.valueOf(obj2);
        aVar.f65465g = true;
        a.EnumC0774a enumC0774a = aVar.f65463e;
        k kVar = k.START_OBJECT;
        k kVar2 = aVar.f65464f;
        if (kVar2 != kVar) {
            enumC0774a.getClass();
            if (enumC0774a == a.EnumC0774a.METADATA_PROPERTY || enumC0774a == a.EnumC0774a.PAYLOAD_PROPERTY) {
                enumC0774a = a.EnumC0774a.WRAPPER_ARRAY;
                aVar.f65463e = enumC0774a;
            }
        }
        int i10 = f.a.f52472a[enumC0774a.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                fVar.l0(aVar.f65459a);
                fVar.A0(aVar.f65462d, strValueOf);
                return aVar;
            }
            if (i10 != 4) {
                fVar.e0();
                fVar.o0(strValueOf);
            } else {
                fVar.f0();
                fVar.n(strValueOf);
            }
        }
        if (kVar2 == kVar) {
            fVar.l0(aVar.f65459a);
            return aVar;
        }
        if (kVar2 == k.START_ARRAY) {
            fVar.e0();
        }
        return aVar;
    }

    @Override // p440vd.d
    public final a f(f fVar, a aVar) throws IOException {
        fVar.getClass();
        k kVar = aVar.f65464f;
        if (kVar == k.START_OBJECT) {
            fVar.m();
        } else if (kVar == k.START_ARRAY) {
            fVar.l();
        }
        if (aVar.f65465g) {
            int i10 = f.a.f52472a[aVar.f65463e.ordinal()];
            if (i10 == 1) {
                Object obj = aVar.f65461c;
                fVar.A0(aVar.f65462d, obj instanceof String ? (String) obj : String.valueOf(obj));
            } else if (i10 != 2 && i10 != 3) {
                if (i10 != 5) {
                    fVar.m();
                    return aVar;
                }
                fVar.l();
                return aVar;
            }
        }
        return aVar;
    }
}
