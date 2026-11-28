package p003A3;

import androidx.work.C9553b;
import bi.C10077p;
import com.apple.android.music.storeapi.model.BagConfig;
import com.google.crypto.tink.shaded.protobuf.AbstractC17752k;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.C0550x;
import p174I3.C2214e;
import p195J3.InterfaceC2489b;
import p258M5.C3615C;
import p413Tf.AbstractC6461c;
import p413Tf.InterfaceC6463e;
import p424U5.C6665z;
import p492Xf.C7837a;
import p872t.InterfaceC23243a;
import p910v5.AbstractC23659p;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: A3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0051f implements C0549w.a, InterfaceC21642d, InterfaceC23243a, InterfaceC6463e, AbstractC23659p.e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f135a;

    public /* synthetic */ C0051f(int i10) {
        this.f135a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static int m131a(int i10, int i11, int i12) {
        return AbstractC17752k.m22865q1(i10) + i11 + i12;
    }

    /* JADX INFO: renamed from: b */
    public static Object m132b(BagConfig bagConfig, String str, Object obj) {
        return new BagConfig.BagValueReader(bagConfig, str, obj).value();
    }

    /* JADX INFO: renamed from: d */
    public static String m133d(String str, StringBuilder sb2) {
        return str + ((Object) sb2);
    }

    /* JADX INFO: renamed from: f */
    public static void m134f(int i10, String str) {
        C0550x.m1062g(str + i10);
    }

    @Override // p872t.InterfaceC23243a, p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        long j10;
        long jM9025a;
        boolean z10;
        int i10 = 0;
        switch (this.f135a) {
            case 3:
                List list = (List) obj;
                if (list == null) {
                    return null;
                }
                List<C6665z.c> list2 = list;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                for (C6665z.c cVar : list2) {
                    List<C9553b> list3 = cVar.f22495q;
                    C9553b c9553b = !list3.isEmpty() ? list3.get(i10) : C9553b.f34583b;
                    UUID uuidFromString = UUID.fromString(cVar.f22479a);
                    C19981l.m26524f(uuidFromString, "fromString(...)");
                    HashSet hashSet = new HashSet(cVar.f22494p);
                    long j11 = cVar.f22483e;
                    C3615C.a aVar = j11 != 0 ? new C3615C.a(j11, cVar.f22484f) : null;
                    C3615C.b bVar = C3615C.b.ENQUEUED;
                    int i11 = cVar.f22486h;
                    ArrayList arrayList2 = arrayList;
                    long j12 = cVar.f22482d;
                    C3615C.b bVar2 = cVar.f22480b;
                    if (bVar2 == bVar) {
                        C0051f c0051f = C6665z.f22451z;
                        jM9025a = C6665z.a.m9025a(bVar2 == bVar && i11 > 0, i11, cVar.f22487i, cVar.f22488j, cVar.f22489k, cVar.f22490l, j11 != 0, j12, cVar.f22484f, j11, cVar.f22492n);
                        j10 = j12;
                    } else {
                        j10 = j12;
                        jM9025a = Long.MAX_VALUE;
                    }
                    arrayList2.add(new C3615C(uuidFromString, cVar.f22480b, hashSet, cVar.f22481c, c9553b, i11, cVar.f22491m, cVar.f22485g, j10, aVar, jM9025a, cVar.f22493o));
                    arrayList = arrayList2;
                    i10 = 0;
                }
                return arrayList;
            default:
                String str = (String) obj;
                AbstractC6461c.a aVar2 = C7837a.f26728g;
                aVar2.getClass();
                int length = str.length() - 1;
                while (true) {
                    if (length < 0) {
                        z10 = true;
                    } else if (aVar2.mo8694c(str.charAt(length))) {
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

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseInstallationsRegistrar.lambda$getComponents$0(c21660v);
    }

    @Override // p910v5.AbstractC23659p.e
    /* JADX INFO: renamed from: e */
    public void mo136e(AbstractC23659p.d dVar, AbstractC23659p abstractC23659p) {
        dVar.mo29991a();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C0051f(InterfaceC2489b.a aVar, C2214e c2214e) {
        this.f135a = 1;
    }
}
