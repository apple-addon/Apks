package p064Ck;

import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.SettingsViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2086X;
import p234L0.C3428u;
import p437V.C6907H;
import p437V.C6930c0;
import p660gk.C18812g;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p963y0.C25223B;
import p985z1.AbstractC25684o;
import p985z1.C25650H;
import p985z1.C25660S;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ck.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0662J implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2215a;

    public /* synthetic */ C0662J(int i10) {
        this.f2215a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f2215a) {
            case 0:
                InterfaceC0700l it = (InterfaceC0700l) obj;
                C19981l.m26525g(it, "it");
                return Boolean.TRUE;
            case 1:
                return Unit.f64582a;
            case 2:
                return SettingsViewModel.signIn$lambda$28((Throwable) obj);
            case 3:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30463c(semantics);
                return Unit.f64582a;
            case 4:
                ((Integer) obj).getClass();
                C6907H c6907h = C6930c0.f23413a;
                return C10085x.f36819a;
            case 5:
                InterfaceC24253L semantics2 = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics2, "$this$semantics");
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Unit> c24252k = C24245D.f81896h;
                Unit unit = Unit.f64582a;
                semantics2.mo11527d(c24252k, unit);
                return unit;
            case 6:
                return EmojiRecentlyUsedDao_Impl.deleteEarliestUsed$lambda$5("DELETE FROM emoji_recently_used WHERE emoji_code_point = (SELECT emoji_code_point FROM emoji_recently_used WHERE last_time_used_in_millis = (SELECT MIN(last_time_used_in_millis) FROM emoji_recently_used))", (InterfaceC21050a) obj);
            case 7:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60473d = true;
                Json.f60474e = false;
                Json.f60476g = true;
                Json.f60470a = true;
                return Unit.f64582a;
            case 8:
                C2086X.b bVar = (C2086X.b) obj;
                bVar.f6754a = 6000;
                bVar.m3473b(C13449BR.negativeOptionDrawable, Float.valueOf(90.0f)).f472b = C25223B.f86043b;
                bVar.m3473b(1500, Float.valueOf(90.0f));
                bVar.m3473b(1800, Float.valueOf(180.0f));
                bVar.m3473b(3000, Float.valueOf(180.0f));
                bVar.m3473b(3300, Float.valueOf(270.0f));
                bVar.m3473b(4500, Float.valueOf(270.0f));
                bVar.m3473b(4800, Float.valueOf(360.0f));
                bVar.m3473b(6000, Float.valueOf(360.0f));
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C25660S c25660s = null;
                String str = obj2 != null ? (String) obj2 : null;
                C19981l.m26522d(str);
                Object obj3 = list.get(1);
                C3428u c3428u = C25650H.f88171j;
                if (!C19981l.m26521c(obj3, Boolean.FALSE) && obj3 != null) {
                    c25660s = (C25660S) ((InterfaceC21233l) c3428u.f11483b).invoke(obj3);
                }
                return new AbstractC25684o.b(str, c25660s, 4);
        }
    }
}
