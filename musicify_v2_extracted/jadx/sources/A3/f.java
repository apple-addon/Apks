package A3;

import C3.C1004w;
import C3.C1005x;
import I3.C1284e;
import J3.InterfaceC1328b;
import M5.C;
import U5.z;
import com.apple.android.music.storeapi.model.BagConfig;
import com.google.crypto.tink.shaded.protobuf.AbstractC4860k;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements C1004w.a, p326pg.d, p389t.a, Tf.e, v5.p.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f174a;

    public /* synthetic */ f(int i10) {
        this.f174a = i10;
    }

    public static int a(int i10, int i11, int i12) {
        return AbstractC4860k.q1(i10) + i11 + i12;
    }

    public static Object b(BagConfig bagConfig, String str, Object obj) {
        return new BagConfig.BagValueReader(bagConfig, str, obj).value();
    }

    public static String d(String str, StringBuilder sb2) {
        return str + ((Object) sb2);
    }

    public static void f(int i10, String str) {
        C1005x.g(str + i10);
    }

    @Override // p389t.a, Tf.e
    public Object apply(Object obj) {
        long j10;
        long jA;
        boolean z10;
        int i10 = 0;
        switch (this.f174a) {
            case 3:
                List list = (List) obj;
                if (list == null) {
                    return null;
                }
                List<z.c> list2 = list;
                ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
                for (z.c cVar : list2) {
                    List<androidx.work.b> list3 = cVar.f22209q;
                    androidx.work.b bVar = !list3.isEmpty() ? list3.get(i10) : androidx.work.b.f34062b;
                    UUID uuidFromString = UUID.fromString(cVar.f22194a);
                    kotlin.jvm.internal.l.f(uuidFromString, "fromString(...)");
                    HashSet hashSet = new HashSet(cVar.f22208p);
                    long j11 = cVar.f22198e;
                    C.a aVar = j11 != 0 ? new C.a(j11, cVar.f22199f) : null;
                    C.b bVar2 = C.b.ENQUEUED;
                    int i11 = cVar.f22201h;
                    ArrayList arrayList2 = arrayList;
                    long j12 = cVar.f22197d;
                    C.b bVar3 = cVar.f22195b;
                    if (bVar3 == bVar2) {
                        f fVar = z.f22168z;
                        jA = z.a.a(bVar3 == bVar2 && i11 > 0, i11, cVar.f22202i, cVar.f22203j, cVar.f22204k, cVar.l, j11 != 0, j12, cVar.f22199f, j11, cVar.f22206n);
                        j10 = j12;
                    } else {
                        j10 = j12;
                        jA = Long.MAX_VALUE;
                    }
                    arrayList2.add(new C(uuidFromString, cVar.f22195b, hashSet, cVar.f22196c, bVar, i11, cVar.f22205m, cVar.f22200g, j10, aVar, jA, cVar.f22207o));
                    arrayList = arrayList2;
                    i10 = 0;
                }
                return arrayList;
            default:
                String str = (String) obj;
                Tf.c.a aVar2 = Xf.a.f26375g;
                aVar2.getClass();
                int length = str.length() - 1;
                while (true) {
                    if (length < 0) {
                        z10 = true;
                    } else if (aVar2.c(str.charAt(length))) {
                        length--;
                    } else {
                        z10 = false;
                    }
                }
                if (z10 && !str.isEmpty()) {
                    return str;
                }
                StringBuilder sb2 = new StringBuilder(str.length() + 16);
                sb2.append('\"');
                while (i10 < str.length()) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                        sb2.append('\\');
                    }
                    sb2.append(cCharAt);
                    i10++;
                }
                sb2.append('\"');
                return sb2.toString();
        }
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseInstallationsRegistrar.lambda$getComponents$0(vVar);
    }

    @Override // v5.p.e
    public void e(v5.p.d dVar, p433v5.p pVar) {
        dVar.a();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ f(InterfaceC1328b.a aVar, C1284e c1284e) {
        this.f174a = 1;
    }
}
