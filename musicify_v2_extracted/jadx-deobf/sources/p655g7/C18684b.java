package p655g7;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12952T0;
import com.apple.android.music.utils.C15510N;
import com.apple.android.music.utils.C15512O;
import com.apple.android.music.utils.C15514P;
import com.apple.android.music.utils.C15532W;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p334Pj.C4677c;
import p484X6.C7680e;
import p679hi.InterfaceC18961a;
import p779nb.AbstractC20779a;
import p803oi.InterfaceC21233l;
import p974yb.C25369a;
import p974yb.C25371c;
import p974yb.C25372d;

/* JADX INFO: renamed from: g7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18684b extends AbstractC20779a {

    /* JADX INFO: renamed from: b */
    public Map<String, ? extends Object> f60210b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: g7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: g7.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60211a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f60212b;

        static {
            int[] iArr = new int[C25371c.b.values().length];
            try {
                iArr[C25371c.b.HSA2Code.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C25371c.b.Authentication.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C25371c.b.DuplicatesInPlaylist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C25371c.b.Default.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C25371c.b.MissingAccount.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C25371c.b.Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f60211a = iArr;
            int[] iArr2 = new int[AbstractC20779a.a.values().length];
            try {
                iArr2[AbstractC20779a.a.Completed.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            f60212b = iArr2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p779nb.AbstractC20779a
    /* JADX INFO: renamed from: a */
    public final String mo24813a(String str) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        switch (str.hashCode()) {
            case -2096875962:
                if (str.equals("AUTHENTICATE_RETRY_BUTTON_CANCEL")) {
                    String string = contextM15193a.getString(R.string.storeapi_cancel);
                    C19981l.m26524f(string, "getString(...)");
                    return string;
                }
                break;
            case -1487179276:
                if (str.equals("EMPTY_ACCOUNT_TITLE")) {
                    String string2 = contextM15193a.getString(R.string.storeapi_title);
                    C19981l.m26524f(string2, "getString(...)");
                    return string2;
                }
                break;
            case -1329246196:
                if (str.equals("EMPTY_ACCOUNT_BUTTON_USE_EXISTING")) {
                    String string3 = contextM15193a.getString(R.string.storeapi_use_existing);
                    C19981l.m26524f(string3, "getString(...)");
                    return string3;
                }
                break;
            case -1193923021:
                if (str.equals("EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT")) {
                    String string4 = contextM15193a.getString(R.string.storeapi_create_account);
                    C19981l.m26524f(string4, "getString(...)");
                    return string4;
                }
                break;
            case 500526396:
                if (str.equals("AUTHENTICATE_RETRY_BUTTON_RETRY")) {
                    String string5 = contextM15193a.getString(R.string.storeapi_retry);
                    C19981l.m26524f(string5, "getString(...)");
                    return string5;
                }
                break;
            case 1690448867:
                if (str.equals("EMPTY_ACCOUNT_BUTTON_CANCEL")) {
                    String string6 = contextM15193a.getString(R.string.storeapi_cancel);
                    C19981l.m26524f(string6, "getString(...)");
                    return string6;
                }
                break;
        }
        throw new RuntimeException("No mapping for key ".concat(str));
    }

    @Override // p779nb.AbstractC20779a
    /* JADX INFO: renamed from: b */
    public final void mo24814b(AbstractC20779a.a state) {
        C19981l.m26525g(state, "state");
        state.toString();
        if (b.f60212b[state.ordinal()] == 1) {
            C4677c c4677c = C15532W.f52575a;
            C15532W.m19381a(C15512O.f52536a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    @Override // p779nb.AbstractC20779a
    /* JADX INFO: renamed from: c */
    public final void mo24815c(C25369a c25369a, Bundle bundle, C12952T0 c12952t0) {
        C25371c.b bVar = c25369a.f87084a;
        if (bVar == null) {
            bVar = C25371c.b.Unknown;
        }
        switch (b.f60211a[bVar.ordinal()]) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 2:
                Object obj = c25369a.f87091h.get("dialogContext");
                a aVar = null;
                String str = obj instanceof String ? (String) obj : null;
                for (a aVar2 : a.values()) {
                    if (C19981l.m26521c(aVar2.name(), str)) {
                        aVar = aVar2;
                        if (aVar == null) {
                            aVar = a.ORGANIC;
                        }
                        C4677c c4677c = C15532W.f52575a;
                        C15532W.m19381a(new C15514P(new C18683a(c25369a, c12952t0, aVar, bundle, 8)));
                        return;
                    }
                }
                if (aVar == null) {
                    aVar = a.ORGANIC;
                }
                C4677c c4677c2 = C15532W.f52575a;
                C15532W.m19381a(new C15514P(new C18683a(c25369a, c12952t0, aVar, bundle, 8)));
                return;
            default:
                throw new C8537n();
        }
    }

    @Override // p779nb.AbstractC20779a
    /* JADX INFO: renamed from: d */
    public final void mo24816d(C25371c c25371c, InterfaceC21233l<? super C25372d, Unit> interfaceC21233l) {
        C4677c c4677c = C15532W.f52575a;
        C15532W.m19381a(new C15510N(new C18683a(c25371c, interfaceC21233l, null, null, 28)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p779nb.AbstractC20779a
    /* JADX INFO: renamed from: e */
    public final Object mo24817e(AbstractC18775c abstractC18775c) {
        C18685c c18685c;
        if (abstractC18775c instanceof C18685c) {
            c18685c = (C18685c) abstractC18775c;
            int i10 = c18685c.f60215c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18685c.f60215c = i10 - Integer.MIN_VALUE;
            } else {
                c18685c = new C18685c(this, abstractC18775c);
            }
        } else {
            c18685c = new C18685c(this, abstractC18775c);
        }
        Object objM10212c = c18685c.f60213a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18685c.f60215c;
        if (i11 == 0) {
            C8541r.m11034b(objM10212c);
            C7680e c7680e = C7680e.f26212a;
            c18685c.f60215c = 1;
            objM10212c = C7680e.m10212c(c7680e, null, c18685c, 3);
            if (objM10212c == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM10212c);
        }
        Boolean bool = (Boolean) objM10212c;
        bool.getClass();
        return bool;
    }
}
