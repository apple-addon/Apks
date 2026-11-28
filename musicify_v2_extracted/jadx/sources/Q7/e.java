package Q7;

import I.W;
import J3.B;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f15698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f15703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<Unit> f15704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p308oi.a<Unit> f15705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f15706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f15707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f15708k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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

    public e() {
        throw null;
    }

    public e(a type, String str, String str2, String str3, Float f10, p308oi.a aVar, p308oi.a aVar2, String str4, String str5, String str6, int i10) {
        int i11 = (i10 & 4) != 0 ? 0 : R.drawable.ic_onboarding_mli_bubbletip_musicarrow;
        str2 = (i10 & 8) != 0 ? null : str2;
        str3 = (i10 & 16) != 0 ? null : str3;
        f10 = (i10 & 32) != 0 ? null : f10;
        aVar = (i10 & 64) != 0 ? null : aVar;
        aVar2 = (i10 & 128) != 0 ? null : aVar2;
        str4 = (i10 & 256) != 0 ? null : str4;
        str5 = (i10 & 512) != 0 ? null : str5;
        str6 = (i10 & 1024) != 0 ? null : str6;
        kotlin.jvm.internal.l.g(type, "type");
        this.f15698a = type;
        this.f15699b = str;
        this.f15700c = i11;
        this.f15701d = str2;
        this.f15702e = str3;
        this.f15703f = f10;
        this.f15704g = aVar;
        this.f15705h = aVar2;
        this.f15706i = str4;
        this.f15707j = str5;
        this.f15708k = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f15698a == eVar.f15698a && kotlin.jvm.internal.l.c(this.f15699b, eVar.f15699b) && this.f15700c == eVar.f15700c && kotlin.jvm.internal.l.c(this.f15701d, eVar.f15701d) && kotlin.jvm.internal.l.c(this.f15702e, eVar.f15702e) && kotlin.jvm.internal.l.c(this.f15703f, eVar.f15703f) && kotlin.jvm.internal.l.c(this.f15704g, eVar.f15704g) && kotlin.jvm.internal.l.c(this.f15705h, eVar.f15705h) && kotlin.jvm.internal.l.c(this.f15706i, eVar.f15706i) && kotlin.jvm.internal.l.c(this.f15707j, eVar.f15707j) && kotlin.jvm.internal.l.c(this.f15708k, eVar.f15708k);
    }

    public final int hashCode() {
        int iHashCode = this.f15698a.hashCode() * 31;
        String str = this.f15699b;
        int iA = W.a(this.f15700c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f15701d;
        int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f15702e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f10 = this.f15703f;
        int iHashCode4 = (iHashCode3 + (f10 == null ? 0 : f10.hashCode())) * 31;
        p308oi.a<Unit> aVar = this.f15704g;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        p308oi.a<Unit> aVar2 = this.f15705h;
        int iHashCode6 = (iHashCode5 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        String str4 = this.f15706i;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f15707j;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f15708k;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActionBanner(type=");
        sb2.append(this.f15698a);
        sb2.append(", title=");
        sb2.append(this.f15699b);
        sb2.append(", drawableRes=");
        sb2.append(this.f15700c);
        sb2.append(", description=");
        sb2.append(this.f15701d);
        sb2.append(", actionText=");
        sb2.append(this.f15702e);
        sb2.append(", progress=");
        sb2.append(this.f15703f);
        sb2.append(", onActionClick=");
        sb2.append(this.f15704g);
        sb2.append(", onDismiss=");
        sb2.append(this.f15705h);
        sb2.append(", metricsAction=");
        sb2.append(this.f15706i);
        sb2.append(", metricsActionUrl=");
        sb2.append(this.f15707j);
        sb2.append(", metricsActionContext=");
        return B.a(sb2, this.f15708k, ")");
    }
}
