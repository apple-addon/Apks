package p343Q7;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2446B;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Q7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4746e {

    /* JADX INFO: renamed from: a */
    public final a f15894a;

    /* JADX INFO: renamed from: b */
    public final String f15895b;

    /* JADX INFO: renamed from: c */
    public final int f15896c;

    /* JADX INFO: renamed from: d */
    public final String f15897d;

    /* JADX INFO: renamed from: e */
    public final String f15898e;

    /* JADX INFO: renamed from: f */
    public final Float f15899f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21222a<Unit> f15900g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC21222a<Unit> f15901h;

    /* JADX INFO: renamed from: i */
    public final String f15902i;

    /* JADX INFO: renamed from: j */
    public final String f15903j;

    /* JADX INFO: renamed from: k */
    public final String f15904k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Q7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a MLI_COMPLETION;
        public static final a MLI_CONNECTIVITY;
        public static final a MLI_INITIATE_IMPORT;
        public static final a MLI_PROGRESS_INDICATOR;

        static {
            a aVar = new a("MLI_INITIATE_IMPORT", 0);
            MLI_INITIATE_IMPORT = aVar;
            a aVar2 = new a("MLI_PROGRESS_INDICATOR", 1);
            MLI_PROGRESS_INDICATOR = aVar2;
            a aVar3 = new a("MLI_CONNECTIVITY", 2);
            MLI_CONNECTIVITY = aVar3;
            a aVar4 = new a("MLI_COMPLETION", 3);
            MLI_COMPLETION = aVar4;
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

    public C4746e() {
        throw null;
    }

    public C4746e(a type, String str, String str2, String str3, Float f10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, String str4, String str5, String str6, int i10) {
        int i11 = (i10 & 4) != 0 ? 0 : R.drawable.ic_onboarding_mli_bubbletip_musicarrow;
        str2 = (i10 & 8) != 0 ? null : str2;
        str3 = (i10 & 16) != 0 ? null : str3;
        f10 = (i10 & 32) != 0 ? null : f10;
        interfaceC21222a = (i10 & 64) != 0 ? null : interfaceC21222a;
        interfaceC21222a2 = (i10 & 128) != 0 ? null : interfaceC21222a2;
        str4 = (i10 & 256) != 0 ? null : str4;
        str5 = (i10 & 512) != 0 ? null : str5;
        str6 = (i10 & 1024) != 0 ? null : str6;
        C19981l.m26525g(type, "type");
        this.f15894a = type;
        this.f15895b = str;
        this.f15896c = i11;
        this.f15897d = str2;
        this.f15898e = str3;
        this.f15899f = f10;
        this.f15900g = interfaceC21222a;
        this.f15901h = interfaceC21222a2;
        this.f15902i = str4;
        this.f15903j = str5;
        this.f15904k = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4746e)) {
            return false;
        }
        C4746e c4746e = (C4746e) obj;
        return this.f15894a == c4746e.f15894a && C19981l.m26521c(this.f15895b, c4746e.f15895b) && this.f15896c == c4746e.f15896c && C19981l.m26521c(this.f15897d, c4746e.f15897d) && C19981l.m26521c(this.f15898e, c4746e.f15898e) && C19981l.m26521c(this.f15899f, c4746e.f15899f) && C19981l.m26521c(this.f15900g, c4746e.f15900g) && C19981l.m26521c(this.f15901h, c4746e.f15901h) && C19981l.m26521c(this.f15902i, c4746e.f15902i) && C19981l.m26521c(this.f15903j, c4746e.f15903j) && C19981l.m26521c(this.f15904k, c4746e.f15904k);
    }

    public final int hashCode() {
        int iHashCode = this.f15894a.hashCode() * 31;
        String str = this.f15895b;
        int iM3470a = C2084W.m3470a(this.f15896c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f15897d;
        int iHashCode2 = (iM3470a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f15898e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f10 = this.f15899f;
        int iHashCode4 = (iHashCode3 + (f10 == null ? 0 : f10.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a = this.f15900g;
        int iHashCode5 = (iHashCode4 + (interfaceC21222a == null ? 0 : interfaceC21222a.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a2 = this.f15901h;
        int iHashCode6 = (iHashCode5 + (interfaceC21222a2 == null ? 0 : interfaceC21222a2.hashCode())) * 31;
        String str4 = this.f15902i;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f15903j;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f15904k;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActionBanner(type=");
        sb2.append(this.f15894a);
        sb2.append(", title=");
        sb2.append(this.f15895b);
        sb2.append(", drawableRes=");
        sb2.append(this.f15896c);
        sb2.append(", description=");
        sb2.append(this.f15897d);
        sb2.append(", actionText=");
        sb2.append(this.f15898e);
        sb2.append(", progress=");
        sb2.append(this.f15899f);
        sb2.append(", onActionClick=");
        sb2.append(this.f15900g);
        sb2.append(", onDismiss=");
        sb2.append(this.f15901h);
        sb2.append(", metricsAction=");
        sb2.append(this.f15902i);
        sb2.append(", metricsActionUrl=");
        sb2.append(this.f15903j);
        sb2.append(", metricsActionContext=");
        return C2446B.m3847a(sb2, this.f15904k, ")");
    }
}
