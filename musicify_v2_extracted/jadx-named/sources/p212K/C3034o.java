package p212K;

import android.content.Context;
import android.view.TextureView;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao_Impl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p234L0.C3428u;
import p377S.C5640w1;
import p419U0.C6543c;
import p437V.C6924Z;
import p438V0.C6989e0;
import p438V0.C7017y;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p865s3.AbstractC23015a;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p985z1.C25650H;
import p985z1.C25651I;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: K.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3034o implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9862a;

    public /* synthetic */ C3034o(int i10) {
        this.f9862a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C7017y c7017y;
        switch (this.f9862a) {
            case 0:
                return new TextureView((Context) obj);
            case 1:
                return obj;
            case 2:
                return ((C5640w1) obj).f19110c;
            case 3:
                List list = (List) obj;
                return new C6924Z(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 4:
                AbstractC23015a initializer = (AbstractC23015a) obj;
                C19981l.m26525g(initializer, "$this$initializer");
                return new FragmentNavigator.ClearEntryStateViewModel();
            case 5:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Unit> c24252k = C24245D.f81896h;
                Unit unit = Unit.f64582a;
                semantics.mo11527d(c24252k, unit);
                return unit;
            case 6:
                return EmojiRecentlyUsedDao_Impl.getAll$lambda$2("SELECT emoji_code_point FROM emoji_recently_used ORDER BY last_time_used_in_millis DESC", (InterfaceC21050a) obj);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                int i10 = C7017y.f23613j;
                C3428u c3428u = C25650H.f88162a;
                Boolean bool = Boolean.FALSE;
                C19981l.m26521c(obj2, bool);
                if (obj2 != null) {
                    c7017y = C19981l.m26521c(obj2, Boolean.FALSE) ? new C7017y(C7017y.f23612i) : new C7017y(C1255m.m2189c(((Integer) obj2).intValue()));
                } else {
                    c7017y = null;
                }
                C19981l.m26522d(c7017y);
                Object obj3 = list2.get(1);
                C25651I c25651i = C25650H.f88187z;
                C19981l.m26521c(obj3, bool);
                C6543c c6543c = obj3 != null ? (C6543c) c25651i.f88192b.invoke(obj3) : null;
                C19981l.m26522d(c6543c);
                Object obj4 = list2.get(2);
                Float f10 = obj4 != null ? (Float) obj4 : null;
                C19981l.m26522d(f10);
                return new C6989e0(c7017y.f23614a, c6543c.f22019a, f10.floatValue());
        }
    }
}
