package O9;

import Sb.I4;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p042bi.v;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f14862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f14863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditorialElement f14864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F<String> f14865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f14866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f14867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f14868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f14869h;

    /* JADX WARN: Multi-variable type inference failed */
    public m(boolean z10, List<? extends MediaEntity> list, EditorialElement editorialElement, F<String> f10, p308oi.a<Unit> aVar, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar, int i10, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar2) {
        this.f14862a = z10;
        this.f14863b = list;
        this.f14864c = editorialElement;
        this.f14865d = f10;
        this.f14866e = aVar;
        this.f14867f = qVar;
        this.f14868g = i10;
        this.f14869h = qVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        W8.c cVar;
        MediaEntity mediaEntity;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int i10 = 3;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            List<MediaEntity> list = this.f14863b;
            boolean z10 = true;
            boolean z11 = this.f14862a && (mediaEntity = (MediaEntity) v.d0(list)) != null && mediaEntity.getContentType() == 9;
            EditorialElement editorialElement = this.f14864c;
            String title = editorialElement.getTitle();
            MediaEntity mediaEntity2 = (MediaEntity) v.b0(list);
            String kind = editorialElement.getKind();
            Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
            if (numValueOf != null && numValueOf.intValue() == 316) {
                cVar = W8.c.f24804a;
            } else if ((numValueOf != null && numValueOf.intValue() == 327) || p300oa.g.d(editorialElement, mediaEntity2) || p300oa.g.f(editorialElement, mediaEntity2)) {
                cVar = W8.c.f24804a;
            } else {
                cVar = kotlin.jvm.internal.l.c(mediaEntity2.getType(), Type.ARTISTS.getType()) ? W8.c.f24809c : W8.c.f24807b;
            }
            MediaEntity mediaEntity3 = (MediaEntity) v.b0(list);
            String kind2 = editorialElement.getKind();
            if (kind2 != null && Integer.parseInt(kind2) == 327) {
                i10 = 4;
            } else if (!p300oa.g.d(editorialElement, mediaEntity3) && !p300oa.g.f(editorialElement, mediaEntity3)) {
                i10 = kotlin.jvm.internal.l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) ? 2 : 1;
            }
            String kind3 = editorialElement.getKind();
            if ((kind3 == null || Integer.parseInt(kind3) != 327) && !z11) {
                z10 = false;
            }
            String kind4 = editorialElement.getKind();
            boolean z12 = kind4 != null && Integer.parseInt(kind4) == 327;
            final F<String> f10 = this.f14865d;
            String str = f10.f62969a;
            final q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.f14867f;
            final int i11 = this.f14868g;
            I4.a(null, title, null, list, cVar, i10, z10, false, z12, str, null, this.f14866e, new q() { // from class: O9.k
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Integer num2 = (Integer) obj;
                    num2.intValue();
                    List entitiesInShelf = (List) obj2;
                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                    kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                    kotlin.jvm.internal.l.g(targetType, "targetType");
                    Bundle bundle = new Bundle();
                    bundle.putInt("KEY_SHELF_INDEX", i11);
                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                    bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, (String) f10.f62969a);
                    qVar.invoke(num2, entitiesInShelf, bundle);
                    return Unit.f62964a;
                }
            }, new l(this.f14869h, f10), this.f14862a, interfaceC6988n2, 0, 0, 2317);
        }
        return Unit.f62964a;
    }
}
