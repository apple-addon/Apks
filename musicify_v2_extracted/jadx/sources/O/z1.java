package O;

import F.C1093a;
import android.net.Uri;
import android.provider.Settings;
import b0.T1.b;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import java.util.List;
import kotlin.Unit;
import p024b0.C3009h1;
import p024b0.C3042t;
import p024b0.C3045u;
import p024b0.InterfaceC2996d0;
import p024b0.T1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14333c;

    public /* synthetic */ z1(Object obj, int i10, Object obj2) {
        this.f14331a = i10;
        this.f14332b = obj;
        this.f14333c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f14331a) {
            case 0:
                ((Long) obj).longValue();
                B1 b10 = (B1) this.f14332b;
                float f10 = b10.f13711e;
                b10.f13711e = 0.0f;
                ((p308oi.l) this.f14333c).invoke(Float.valueOf(f10));
                return Unit.f62964a;
            case 1:
                return RestrictionsSettingsViewModel.getPreferenceItems$lambda$3((RestrictionsSettingsViewModel) this.f14332b, (p308oi.a) this.f14333c, ((Boolean) obj).booleanValue());
            case 2:
                C1093a<String, List<androidx.work.b>> _tmpMap = (C1093a) obj;
                kotlin.jvm.internal.l.g(_tmpMap, "_tmpMap");
                ((U5.S) this.f14332b).C((p295o5.a) this.f14333c, _tmpMap);
                return Unit.f62964a;
            case 3:
                W.v0 v0Var = (W.v0) this.f14332b;
                F.L<Object> l = v0Var.f24630c;
                Object obj2 = this.f14333c;
                l.i(obj2);
                return new W.u0(v0Var, obj2);
            case 4:
                Uri uriFor = Settings.System.getUriFor("show_password");
                InterfaceC2996d0 interfaceC2996d0 = (InterfaceC2996d0) this.f14332b;
                C3045u c3045u = (C3045u) this.f14333c;
                interfaceC2996d0.c(uriFor, c3045u);
                return new C3042t(interfaceC2996d0, c3045u);
            case 5:
                T1 t9 = (T1) this.f14332b;
                M0.q<p308oi.l<C3009h1, Unit>> qVar = t9.f34378c;
                p308oi.l<C3009h1, Unit> lVar = (p308oi.l) this.f14333c;
                qVar.add(lVar);
                return t9.new b(lVar);
            case 6:
                return EmojiDao_Impl.delete$lambda$2((EmojiDao_Impl) this.f14332b, (Emoji) this.f14333c, (p295o5.a) obj);
            default:
                String str = (String) this.f14332b;
                String str2 = (String) this.f14333c;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM cached_recommendation WHERE id = ? AND parentId = ?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.J(2, str2);
                    int iF = Bi.e.f(cVarJ0, "id");
                    int iF2 = Bi.e.f(cVarJ0, "type");
                    int iF3 = Bi.e.f(cVarJ0, "parentId");
                    int iF4 = Bi.e.f(cVarJ0, "index");
                    int iF5 = Bi.e.f(cVarJ0, "urlParamsHash");
                    int iF6 = Bi.e.f(cVarJ0, "expiration");
                    int iF7 = Bi.e.f(cVarJ0, "parentExpiration");
                    int iF8 = Bi.e.f(cVarJ0, "parentMeta");
                    int iF9 = Bi.e.f(cVarJ0, "data");
                    int iF10 = Bi.e.f(cVarJ0, "dataSize");
                    p319p9.b bVar = null;
                    if (cVarJ0.H0()) {
                        p319p9.b bVar2 = new p319p9.b();
                        String strY0 = cVarJ0.y0(iF);
                        kotlin.jvm.internal.l.g(strY0, "<set-?>");
                        bVar2.f68166a = strY0;
                        String strY1 = cVarJ0.y0(iF2);
                        kotlin.jvm.internal.l.g(strY1, "<set-?>");
                        bVar2.f68167b = strY1;
                        String strY2 = cVarJ0.y0(iF3);
                        kotlin.jvm.internal.l.g(strY2, "<set-?>");
                        bVar2.f68168c = strY2;
                        bVar2.f68169d = (int) cVarJ0.n0(iF4);
                        bVar2.f68170e = (int) cVarJ0.n0(iF5);
                        if (cVarJ0.N(iF6)) {
                            bVar2.f68171f = null;
                        } else {
                            bVar2.f68171f = Long.valueOf(cVarJ0.n0(iF6));
                        }
                        if (cVarJ0.N(iF7)) {
                            bVar2.f68172g = null;
                        } else {
                            bVar2.f68172g = Long.valueOf(cVarJ0.n0(iF7));
                        }
                        if (cVarJ0.N(iF8)) {
                            bVar2.f68173h = null;
                        } else {
                            bVar2.f68173h = cVarJ0.y0(iF8);
                        }
                        if (cVarJ0.N(iF9)) {
                            bVar2.f68174i = null;
                        } else {
                            bVar2.f68174i = cVarJ0.y0(iF9);
                        }
                        if (cVarJ0.N(iF10)) {
                            bVar2.f68175j = null;
                        } else {
                            bVar2.f68175j = Integer.valueOf((int) cVarJ0.n0(iF10));
                        }
                        bVar = bVar2;
                    }
                    return bVar;
                } finally {
                    cVarJ0.close();
                }
        }
    }
}
