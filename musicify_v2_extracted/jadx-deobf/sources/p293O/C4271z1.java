package p293O;

import android.net.Uri;
import android.provider.Settings;
import androidx.work.C9553b;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p108F.C1185L;
import p108F.C1199a;
import p253M0.C3584q;
import p424U5.C6634S;
import p457W.C7355u0;
import p457W.C7357v0;
import p558b0.C9639T1;
import p558b0.C9639T1.b;
import p558b0.C9685h1;
import p558b0.C9719t;
import p558b0.C9722u;
import p558b0.InterfaceC9671d0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p815p9.C21535b;

/* JADX INFO: renamed from: O.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4271z1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14512a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14513b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14514c;

    public /* synthetic */ C4271z1(Object obj, int i10, Object obj2) {
        this.f14512a = i10;
        this.f14513b = obj;
        this.f14514c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f14512a) {
            case 0:
                ((Long) obj).longValue();
                C4146B1 c4146b1 = (C4146B1) this.f14513b;
                float f10 = c4146b1.f13885e;
                c4146b1.f13885e = 0.0f;
                ((InterfaceC21233l) this.f14514c).invoke(Float.valueOf(f10));
                return Unit.f64582a;
            case 1:
                return RestrictionsSettingsViewModel.getPreferenceItems$lambda$3((RestrictionsSettingsViewModel) this.f14513b, (InterfaceC21222a) this.f14514c, ((Boolean) obj).booleanValue());
            case 2:
                C1199a<String, List<C9553b>> _tmpMap = (C1199a) obj;
                C19981l.m26525g(_tmpMap, "_tmpMap");
                ((C6634S) this.f14513b).m8990C((InterfaceC21050a) this.f14514c, _tmpMap);
                return Unit.f64582a;
            case 3:
                C7357v0 c7357v0 = (C7357v0) this.f14513b;
                C1185L<Object> c1185l = c7357v0.f24952c;
                Object obj2 = this.f14514c;
                c1185l.m2052i(obj2);
                return new C7355u0(c7357v0, obj2);
            case 4:
                Uri uriFor = Settings.System.getUriFor("show_password");
                InterfaceC9671d0 interfaceC9671d0 = (InterfaceC9671d0) this.f14513b;
                C9722u c9722u = (C9722u) this.f14514c;
                interfaceC9671d0.mo14021c(uriFor, c9722u);
                return new C9719t(interfaceC9671d0, c9722u);
            case 5:
                C9639T1 c9639t1 = (C9639T1) this.f14513b;
                C3584q<InterfaceC21233l<C9685h1, Unit>> c3584q = c9639t1.f34905c;
                InterfaceC21233l<C9685h1, Unit> interfaceC21233l = (InterfaceC21233l) this.f14514c;
                c3584q.add(interfaceC21233l);
                return c9639t1.new b(interfaceC21233l);
            case 6:
                return EmojiDao_Impl.delete$lambda$2((EmojiDao_Impl) this.f14513b, (Emoji) this.f14514c, (InterfaceC21050a) obj);
            default:
                String str = (String) this.f14513b;
                String str2 = (String) this.f14514c;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM cached_recommendation WHERE id = ? AND parentId = ?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13840J(2, str2);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "type");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "parentId");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "index");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "urlParamsHash");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "expiration");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "parentExpiration");
                    int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, "parentMeta");
                    int iM737f9 = C0414e.m737f(interfaceC21052cMo24558J0, "data");
                    int iM737f10 = C0414e.m737f(interfaceC21052cMo24558J0, "dataSize");
                    C21535b c21535b = null;
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        C21535b c21535b2 = new C21535b();
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        C19981l.m26525g(strMo13849y0, "<set-?>");
                        c21535b2.f69853a = strMo13849y0;
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f2);
                        C19981l.m26525g(strMo13849y1, "<set-?>");
                        c21535b2.f69854b = strMo13849y1;
                        String strMo13849y2 = interfaceC21052cMo24558J0.mo13849y0(iM737f3);
                        C19981l.m26525g(strMo13849y2, "<set-?>");
                        c21535b2.f69855c = strMo13849y2;
                        c21535b2.f69856d = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f4);
                        c21535b2.f69857e = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f5);
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f6)) {
                            c21535b2.f69858f = null;
                        } else {
                            c21535b2.f69858f = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(iM737f6));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f7)) {
                            c21535b2.f69859g = null;
                        } else {
                            c21535b2.f69859g = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(iM737f7));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f8)) {
                            c21535b2.f69860h = null;
                        } else {
                            c21535b2.f69860h = interfaceC21052cMo24558J0.mo13849y0(iM737f8);
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f9)) {
                            c21535b2.f69861i = null;
                        } else {
                            c21535b2.f69861i = interfaceC21052cMo24558J0.mo13849y0(iM737f9);
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f10)) {
                            c21535b2.f69862j = null;
                        } else {
                            c21535b2.f69862j = Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(iM737f10));
                        }
                        c21535b = c21535b2;
                    }
                    return c21535b;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
        }
    }
}
