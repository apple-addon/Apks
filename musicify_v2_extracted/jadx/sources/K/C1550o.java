package K;

import V0.C2558y;
import android.content.Context;
import android.view.TextureView;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: K.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1550o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9750a;

    public /* synthetic */ C1550o(int i10) {
        this.f9750a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C2558y c2558y;
        switch (this.f9750a) {
            case 0:
                return new TextureView((Context) obj);
            case 1:
                return obj;
            case 2:
                return ((S.w1) obj).f18869c;
            case 3:
                List list = (List) obj;
                return new V.Z(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 4:
                p374s3.a initializer = (p374s3.a) obj;
                kotlin.jvm.internal.l.g(initializer, "$this$initializer");
                return new FragmentNavigator.ClearEntryStateViewModel();
            case 5:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                p447w1.K<Unit> k10 = p447w1.D.f80073h;
                Unit unit = Unit.f62964a;
                semantics.d(k10, unit);
                return unit;
            case 6:
                return EmojiRecentlyUsedDao_Impl.getAll$lambda$2("SELECT emoji_code_point FROM emoji_recently_used ORDER BY last_time_used_in_millis DESC", (p295o5.a) obj);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                int i10 = C2558y.f23312j;
                L0.u uVar = p507z1.H.f86247a;
                Boolean bool = Boolean.FALSE;
                kotlin.jvm.internal.l.c(obj2, bool);
                if (obj2 != null) {
                    c2558y = kotlin.jvm.internal.l.c(obj2, Boolean.FALSE) ? new C2558y(C2558y.f23311i) : new C2558y(F3.m.c(((Integer) obj2).intValue()));
                } else {
                    c2558y = null;
                }
                kotlin.jvm.internal.l.d(c2558y);
                Object obj3 = list2.get(1);
                p507z1.I i11 = p507z1.H.f86270z;
                kotlin.jvm.internal.l.c(obj3, bool);
                U0.c cVar = obj3 != null ? (U0.c) i11.f86275b.invoke(obj3) : null;
                kotlin.jvm.internal.l.d(cVar);
                Object obj4 = list2.get(2);
                Float f10 = obj4 != null ? (Float) obj4 : null;
                kotlin.jvm.internal.l.d(f10);
                return new V0.e0(c2558y.f23313a, cVar.f21743a, f10.floatValue());
        }
    }
}
