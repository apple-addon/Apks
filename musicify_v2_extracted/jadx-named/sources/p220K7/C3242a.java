package p220K7;

import p006A6.C0087m;
import p134G4.C1505A;

/* JADX INFO: renamed from: K7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3242a {

    /* JADX INFO: renamed from: a */
    public String f10817a;

    /* JADX INFO: renamed from: b */
    public String f10818b;

    /* JADX INFO: renamed from: c */
    public String f10819c;

    /* JADX INFO: renamed from: d */
    public String f10820d;

    /* JADX INFO: renamed from: e */
    public String f10821e;

    /* JADX INFO: renamed from: f */
    public String f10822f;

    /* JADX INFO: renamed from: g */
    public boolean f10823g;

    /* JADX INFO: renamed from: h */
    public String f10824h;

    /* JADX INFO: renamed from: i */
    public int f10825i;

    public final String toString() {
        String str = this.f10817a;
        String str2 = this.f10819c;
        String str3 = this.f10820d;
        String str4 = this.f10821e;
        boolean z10 = this.f10823g;
        String str5 = this.f10824h;
        StringBuilder sbM226b = C0087m.m226b("DisplayInfo(title=", str, ", subDescription=", str2, ", subDescription2=");
        C1505A.m2596c(sbM226b, str3, ", subText=", str4, ", isSelected=");
        sbM226b.append(z10);
        sbM226b.append(", id=");
        sbM226b.append(str5);
        sbM226b.append(")");
        return sbM226b.toString();
    }
}
