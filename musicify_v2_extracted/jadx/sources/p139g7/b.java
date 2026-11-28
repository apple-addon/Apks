package p139g7;

import X6.e;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.T0;
import com.apple.android.music.utils.N;
import com.apple.android.music.utils.O;
import com.apple.android.music.utils.P;
import com.apple.android.music.utils.W;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p496yb.c;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends p280nb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, ? extends Object> f58655b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CARRIER;
        public static final a ICLOUD;
        public static final a ORGANIC;
        public static final a SDK;

        static {
            a aVar = new a("ORGANIC", 0);
            ORGANIC = aVar;
            a aVar2 = new a("ICLOUD", 1);
            ICLOUD = aVar2;
            a aVar3 = new a("SDK", 2);
            SDK = aVar3;
            a aVar4 = new a("CARRIER", 3);
            CARRIER = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: g7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0695b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f58657b;

        static {
            int[] iArr = new int[c.b.values().length];
            try {
                iArr[c.b.HSA2Code.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.b.Authentication.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.b.DuplicatesInPlaylist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.b.Default.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.b.MissingAccount.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.b.Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f58656a = iArr;
            int[] iArr2 = new int[p280nb.a.EnumC0778a.values().length];
            try {
                iArr2[p280nb.a.EnumC0778a.Completed.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            f58657b = iArr2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p280nb.a
    public final String a(String str) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        switch (str.hashCode()) {
            case -2096875962:
                if (str.equals("AUTHENTICATE_RETRY_BUTTON_CANCEL")) {
                    String string = contextA.getString(R.string.storeapi_cancel);
                    l.f(string, "getString(...)");
                    return string;
                }
                break;
            case -1487179276:
                if (str.equals("EMPTY_ACCOUNT_TITLE")) {
                    String string2 = contextA.getString(R.string.storeapi_title);
                    l.f(string2, "getString(...)");
                    return string2;
                }
                break;
            case -1329246196:
                if (str.equals("EMPTY_ACCOUNT_BUTTON_USE_EXISTING")) {
                    String string3 = contextA.getString(R.string.storeapi_use_existing);
                    l.f(string3, "getString(...)");
                    return string3;
                }
                break;
            case -1193923021:
                if (str.equals("EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT")) {
                    String string4 = contextA.getString(R.string.storeapi_create_account);
                    l.f(string4, "getString(...)");
                    return string4;
                }
                break;
            case 500526396:
                if (str.equals("AUTHENTICATE_RETRY_BUTTON_RETRY")) {
                    String string5 = contextA.getString(R.string.storeapi_retry);
                    l.f(string5, "getString(...)");
                    return string5;
                }
                break;
            case 1690448867:
                if (str.equals("EMPTY_ACCOUNT_BUTTON_CANCEL")) {
                    String string6 = contextA.getString(R.string.storeapi_cancel);
                    l.f(string6, "getString(...)");
                    return string6;
                }
                break;
        }
        throw new RuntimeException("No mapping for key ".concat(str));
    }

    @Override // p280nb.a
    public final void b(p280nb.a.EnumC0778a state) {
        l.g(state, "state");
        state.toString();
        if (C0695b.f58657b[state.ordinal()] == 1) {
            Pj.c cVar = W.f51194a;
            W.a(O.f51156a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    @Override // p280nb.a
    public final void c(p496yb.a aVar, Bundle bundle, T0 t9) {
        c.b bVar = aVar.f85191a;
        if (bVar == null) {
            bVar = c.b.Unknown;
        }
        switch (C0695b.f58656a[bVar.ordinal()]) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 2:
                Object obj = aVar.f85198h.get("dialogContext");
                a aVar2 = null;
                String str = obj instanceof String ? (String) obj : null;
                for (a aVar3 : a.values()) {
                    if (l.c(aVar3.name(), str)) {
                        aVar2 = aVar3;
                        if (aVar2 == null) {
                            aVar2 = a.ORGANIC;
                        }
                        Pj.c cVar = W.f51194a;
                        W.a(new P(new p139g7.a(aVar, t9, aVar2, bundle, 8)));
                        return;
                    }
                }
                if (aVar2 == null) {
                    aVar2 = a.ORGANIC;
                }
                Pj.c cVar2 = W.f51194a;
                W.a(new P(new p139g7.a(aVar, t9, aVar2, bundle, 8)));
                return;
            default:
                throw new n();
        }
    }

    @Override // p280nb.a
    public final void d(c cVar, p308oi.l<? super d, Unit> lVar) {
        Pj.c cVar2 = W.f51194a;
        W.a(new N(new p139g7.a(cVar, lVar, null, null, 28)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p280nb.a
    public final Object e(p150gi.c cVar) {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f58660c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f58660c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objC = cVar2.f58658a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f58660c;
        if (i11 == 0) {
            r.b(objC);
            e eVar = e.f25863a;
            cVar2.f58660c = 1;
            objC = e.c(eVar, null, cVar2, 3);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objC);
        }
        Boolean bool = (Boolean) objC;
        bool.getClass();
        return bool;
    }
}
