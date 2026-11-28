package p303O9;

import android.os.Bundle;
import bi.C10083v;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5883I4;
import p466W8.EnumC7426c;
import p795oa.C21151g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4421m implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f15051a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<MediaEntity> f15052b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EditorialElement f15053c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<String> f15054d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f15055e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f15056f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f15057g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f15058h;

    /* JADX WARN: Multi-variable type inference failed */
    public C4421m(boolean z10, List<? extends MediaEntity> list, EditorialElement editorialElement, C19964F<String> c19964f, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q, int i10, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q2) {
        this.f15051a = z10;
        this.f15052b = list;
        this.f15053c = editorialElement;
        this.f15054d = c19964f;
        this.f15055e = interfaceC21222a;
        this.f15056f = interfaceC21238q;
        this.f15057g = i10;
        this.f15058h = interfaceC21238q2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        EnumC7426c enumC7426c;
        MediaEntity mediaEntity;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int i10 = 3;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            List<MediaEntity> list = this.f15052b;
            boolean z10 = true;
            boolean z11 = this.f15051a && (mediaEntity = (MediaEntity) C10083v.m14448d0(list)) != null && mediaEntity.getContentType() == 9;
            EditorialElement editorialElement = this.f15053c;
            String title = editorialElement.getTitle();
            MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14446b0(list);
            String kind = editorialElement.getKind();
            Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
            if (numValueOf != null && numValueOf.intValue() == 316) {
                enumC7426c = EnumC7426c.f25134a;
            } else if ((numValueOf != null && numValueOf.intValue() == 327) || C21151g.m27860d(editorialElement, mediaEntity2) || C21151g.m27862f(editorialElement, mediaEntity2)) {
                enumC7426c = EnumC7426c.f25134a;
            } else {
                enumC7426c = C19981l.m26521c(mediaEntity2.getType(), Type.ARTISTS.getType()) ? EnumC7426c.f25139c : EnumC7426c.f25137b;
            }
            MediaEntity mediaEntity3 = (MediaEntity) C10083v.m14446b0(list);
            String kind2 = editorialElement.getKind();
            if (kind2 != null && Integer.parseInt(kind2) == 327) {
                i10 = 4;
            } else if (!C21151g.m27860d(editorialElement, mediaEntity3) && !C21151g.m27862f(editorialElement, mediaEntity3)) {
                i10 = C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) ? 2 : 1;
            }
            String kind3 = editorialElement.getKind();
            if ((kind3 == null || Integer.parseInt(kind3) != 327) && !z11) {
                z10 = false;
            }
            String kind4 = editorialElement.getKind();
            boolean z12 = kind4 != null && Integer.parseInt(kind4) == 327;
            final C19964F<String> c19964f = this.f15054d;
            String str = c19964f.f64587a;
            final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f15056f;
            final int i11 = this.f15057g;
            C5883I4.m8336a(null, title, null, list, enumC7426c, i10, z10, false, z12, str, null, this.f15055e, new InterfaceC21238q() { // from class: O9.k
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Integer num2 = (Integer) obj;
                    num2.intValue();
                    List entitiesInShelf = (List) obj2;
                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                    C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                    C19981l.m26525g(targetType, "targetType");
                    Bundle bundle = new Bundle();
                    bundle.putInt("KEY_SHELF_INDEX", i11);
                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                    bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, (String) c19964f.f64587a);
                    interfaceC21238q.invoke(num2, entitiesInShelf, bundle);
                    return Unit.f64582a;
                }
            }, new C4420l(this.f15058h, c19964f), this.f15051a, interfaceC25604n2, 0, 0, 2317);
        }
        return Unit.f64582a;
    }
}
