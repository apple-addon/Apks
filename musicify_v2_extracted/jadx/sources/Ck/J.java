package Ck;

import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.model.SettingsViewModel;
import java.util.List;
import kotlin.Unit;
import p507z1.AbstractC7027o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2217a;

    public /* synthetic */ J(int i10) {
        this.f2217a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f2217a) {
            case 0:
                InterfaceC1027l it = (InterfaceC1027l) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.TRUE;
            case 1:
                return Unit.f62964a;
            case 2:
                return SettingsViewModel.signIn$lambda$28((Throwable) obj);
            case 3:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.c(semantics);
                return Unit.f62964a;
            case 4:
                ((Integer) obj).getClass();
                V.H h3 = V.c0.f23116a;
                return p042bi.x.f36258a;
            case 5:
                p447w1.L semantics2 = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics2, "$this$semantics");
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                p447w1.K<Unit> k10 = p447w1.D.f80073h;
                Unit unit = Unit.f62964a;
                semantics2.d(k10, unit);
                return unit;
            case 6:
                return EmojiRecentlyUsedDao_Impl.deleteEarliestUsed$lambda$5("DELETE FROM emoji_recently_used WHERE emoji_code_point = (SELECT emoji_code_point FROM emoji_recently_used WHERE last_time_used_in_millis = (SELECT MIN(last_time_used_in_millis) FROM emoji_recently_used))", (p295o5.a) obj);
            case 7:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58913d = true;
                Json.f58914e = false;
                Json.f58916g = true;
                Json.f58910a = true;
                return Unit.f62964a;
            case 8:
                I.X.b bVar = (I.X.b) obj;
                bVar.f6689a = 6000;
                bVar.b(BR.negativeOptionDrawable, Float.valueOf(90.0f)).f500b = p486y0.B.f84181b;
                bVar.b(1500, Float.valueOf(90.0f));
                bVar.b(1800, Float.valueOf(180.0f));
                bVar.b(3000, Float.valueOf(180.0f));
                bVar.b(3300, Float.valueOf(270.0f));
                bVar.b(4500, Float.valueOf(270.0f));
                bVar.b(4800, Float.valueOf(360.0f));
                bVar.b(6000, Float.valueOf(360.0f));
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                p507z1.S s10 = null;
                String str = obj2 != null ? (String) obj2 : null;
                kotlin.jvm.internal.l.d(str);
                Object obj3 = list.get(1);
                L0.u uVar = p507z1.H.f86256j;
                if (!kotlin.jvm.internal.l.c(obj3, Boolean.FALSE) && obj3 != null) {
                    s10 = (p507z1.S) ((p308oi.l) uVar.f11357b).invoke(obj3);
                }
                return new AbstractC7027o.b(str, s10, 4);
        }
    }
}
