package K7;

import A6.m;
import G4.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10703i;

    public final String toString() {
        String str = this.f10695a;
        String str2 = this.f10697c;
        String str3 = this.f10698d;
        String str4 = this.f10699e;
        boolean z10 = this.f10701g;
        String str5 = this.f10702h;
        StringBuilder sbB = m.b("DisplayInfo(title=", str, ", subDescription=", str2, ", subDescription2=");
        A.c(sbB, str3, ", subText=", str4, ", isSelected=");
        sbB.append(z10);
        sbB.append(", id=");
        sbB.append(str5);
        sbB.append(")");
        return sbB.toString();
    }
}
