package p298O4;

import android.net.Uri;
import bi.C10076o;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p295O1.C4296j;
import p295O1.C4297k;
import p389Sb.EnumC5929P1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C23875B3;
import p927w7.C24363i0;
import p958xh.C25151Q;
import p985z1.C25689t;
import p985z1.C25691v;

/* JADX INFO: renamed from: O4.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4393z implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14935a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14936b;

    public /* synthetic */ C4393z(Object obj, int i10) {
        this.f14935a = i10;
        this.f14936b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = null;
        Object obj2 = this.f14936b;
        switch (this.f14935a) {
            case 0:
                String str = ((C4348E) obj2).f14793a;
                if (str == null) {
                    return null;
                }
                Uri uri = Uri.parse(str);
                C19981l.m26524f(uri, "parse(...)");
                if (uri.getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Uri uri2 = Uri.parse(str);
                C19981l.m26524f(uri2, "parse(...)");
                String fragment = uri2.getFragment();
                StringBuilder sb2 = new StringBuilder();
                C19981l.m26522d(fragment);
                C4348E.m6653a(fragment, arrayList, sb2);
                return new Pair(arrayList, sb2.toString());
            case 1:
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) obj2;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(EnumC5929P1.Start);
                }
                return Unit.f64582a;
            case 2:
                return Float.valueOf(((Number) ((C2098c) obj2).m3481d()).floatValue());
            case 3:
                return new C4296j(((C4297k) obj2).m6488c());
            case 4:
                int i10 = AlbumPageFragment.f40849k;
                ((AlbumPageFragment) obj2).m15607y1().consumeAutoPlay();
                return Unit.f64582a;
            case 5:
                return (EnumC15469u0) ((C25151Q) obj2).m31288b();
            case 6:
                Error error = (Error) obj2;
                return "createProfile(): rejected status=" + (error != null ? error.getStatus() : null) + " code=" + (error != null ? error.getCode() : null) + " detail=" + (error != null ? error.getDetail() : null);
            case 7:
                return C23875B3.f79762a;
            case 8:
                int i11 = C24363i0.f82327a;
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            default:
                ArrayList arrayList2 = ((C25689t) obj2).f88327e;
                if (!arrayList2.isEmpty()) {
                    obj = arrayList2.get(0);
                    float fMo3108c = ((C25691v) obj).f88335a.mo3108c();
                    int iM14389s = C10076o.m14389s(arrayList2);
                    if (1 <= iM14389s) {
                        int i12 = 1;
                        while (true) {
                            Object obj3 = arrayList2.get(i12);
                            float fMo3108c2 = ((C25691v) obj3).f88335a.mo3108c();
                            if (Float.compare(fMo3108c, fMo3108c2) < 0) {
                                obj = obj3;
                                fMo3108c = fMo3108c2;
                            }
                            if (i12 != iM14389s) {
                                i12++;
                            }
                        }
                    }
                }
                C25691v c25691v = (C25691v) obj;
                return Float.valueOf(c25691v != null ? c25691v.f88335a.mo3108c() : 0.0f);
        }
    }
}
