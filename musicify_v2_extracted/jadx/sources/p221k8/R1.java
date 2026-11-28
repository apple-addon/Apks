package p221k8;

import Sb.I4;
import U.InterfaceC2404d;
import W8.c;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.P1;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R1 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Relationship f62155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f62156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p<String, String, Unit> f62160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f62161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f62162h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f62163j;

    /* JADX WARN: Multi-variable type inference failed */
    public R1(Relationship relationship, List<? extends MediaEntity> list, int i10, String str, String str2, p<? super String, ? super String, Unit> pVar, String str3, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar2) {
        this.f62155a = relationship;
        this.f62156b = list;
        this.f62157c = i10;
        this.f62158d = str;
        this.f62159e = str2;
        this.f62160f = pVar;
        this.f62161g = str3;
        this.f62162h = qVar;
        this.f62163j = qVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        c cVar;
        a aVar;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String title = this.f62155a.getTitle();
            final int i10 = this.f62157c;
            if (i10 == 0) {
                cVar = c.f24810d;
            } else {
                cVar = i10 == 1 ? c.f24807b : c.f24807b;
            }
            c cVar2 = cVar;
            interfaceC6988n2.P(-1007028575);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            String str = this.f62159e;
            if (str == null || str.length() == 0) {
                aVar = null;
            } else {
                interfaceC6988n2.P(-1007026676);
                p<String, String, Unit> pVar = this.f62160f;
                boolean zO = interfaceC6988n2.O(pVar);
                String str2 = this.f62161g;
                boolean zO2 = zO | interfaceC6988n2.O(str2) | interfaceC6988n2.O(str);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == c0912a) {
                    objA = new P1(pVar, str2, str, 2);
                    interfaceC6988n2.t(objA);
                }
                aVar = (a) objA;
                interfaceC6988n2.J();
            }
            a aVar2 = aVar;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1007019826);
            boolean zE = interfaceC6988n2.e(i10);
            final q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.f62162h;
            boolean zO3 = zE | interfaceC6988n2.O(qVar);
            Object objA2 = interfaceC6988n2.A();
            if (zO3 || objA2 == c0912a) {
                objA2 = new q() { // from class: k8.Q1
                    @Override // p308oi.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Integer num2 = (Integer) obj;
                        num2.intValue();
                        List entitiesInShelf = (List) obj2;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                        l.g(entitiesInShelf, "entitiesInShelf");
                        l.g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_SHELF_INDEX", i10);
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        qVar.invoke(num2, entitiesInShelf, bundle);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            q qVar2 = (q) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1007004865);
            q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar3 = this.f62163j;
            boolean zO4 = interfaceC6988n2.O(qVar3);
            Object objA3 = interfaceC6988n2.A();
            if (zO4 || objA3 == c0912a) {
                objA3 = new p024b0.R1(qVar3, 2);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            I4.a(null, title, null, this.f62156b, cVar2, 0, false, false, false, this.f62158d, null, aVar2, qVar2, (p) objA3, false, interfaceC6988n2, 0, 0, 35789);
        }
        return Unit.f62964a;
    }
}
