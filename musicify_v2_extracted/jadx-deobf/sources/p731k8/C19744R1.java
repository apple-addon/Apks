package p731k8;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5883I4;
import p418U.InterfaceC6518d;
import p466W8.EnumC7426c;
import p558b0.C9628P1;
import p558b0.C9633R1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19744R1 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Relationship f63766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<MediaEntity> f63767b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f63768c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f63769d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f63770e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21237p<String, String, Unit> f63771f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f63772g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f63773h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f63774j;

    /* JADX WARN: Multi-variable type inference failed */
    public C19744R1(Relationship relationship, List<? extends MediaEntity> list, int i10, String str, String str2, InterfaceC21237p<? super String, ? super String, Unit> interfaceC21237p, String str3, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q2) {
        this.f63766a = relationship;
        this.f63767b = list;
        this.f63768c = i10;
        this.f63769d = str;
        this.f63770e = str2;
        this.f63771f = interfaceC21237p;
        this.f63772g = str3;
        this.f63773h = interfaceC21238q;
        this.f63774j = interfaceC21238q2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        EnumC7426c enumC7426c;
        InterfaceC21222a interfaceC21222a;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String title = this.f63766a.getTitle();
            final int i10 = this.f63768c;
            if (i10 == 0) {
                enumC7426c = EnumC7426c.f25140d;
            } else {
                enumC7426c = i10 == 1 ? EnumC7426c.f25137b : EnumC7426c.f25137b;
            }
            EnumC7426c enumC7426c2 = enumC7426c;
            interfaceC25604n2.mo31810P(-1007028575);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            String str = this.f63770e;
            if (str == null || str.length() == 0) {
                interfaceC21222a = null;
            } else {
                interfaceC25604n2.mo31810P(-1007026676);
                InterfaceC21237p<String, String, Unit> interfaceC21237p = this.f63771f;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21237p);
                String str2 = this.f63772g;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(str2) | interfaceC25604n2.mo31809O(str);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == c26305a) {
                    objMo31795A = new C9628P1(interfaceC21237p, str2, str, 2);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
            }
            InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1007019826);
            boolean zMo31815e = interfaceC25604n2.mo31815e(i10);
            final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f63773h;
            boolean zMo31809O3 = zMo31815e | interfaceC25604n2.mo31809O(interfaceC21238q);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21238q() { // from class: k8.Q1
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Integer num2 = (Integer) obj;
                        num2.intValue();
                        List entitiesInShelf = (List) obj2;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                        C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                        C19981l.m26525g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_SHELF_INDEX", i10);
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        interfaceC21238q.invoke(num2, entitiesInShelf, bundle);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1007004865);
            InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q3 = this.f63774j;
            boolean zMo31809O4 = interfaceC25604n2.mo31809O(interfaceC21238q3);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O4 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C9633R1(interfaceC21238q3, 2);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            C5883I4.m8336a(null, title, null, this.f63767b, enumC7426c2, 0, false, false, false, this.f63769d, null, interfaceC21222a2, interfaceC21238q2, (InterfaceC21237p) objMo31795A3, false, interfaceC25604n2, 0, 0, 35789);
        }
        return Unit.f64582a;
    }
}
