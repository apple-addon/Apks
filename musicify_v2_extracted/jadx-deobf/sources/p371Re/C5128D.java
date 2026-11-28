package p371Re;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import ne.C20856m;
import p174I3.C2212d;

/* JADX INFO: renamed from: Re.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5128D {

    /* JADX INFO: renamed from: a */
    public final String f17431a;

    /* JADX INFO: renamed from: b */
    public final String f17432b;

    /* JADX INFO: renamed from: c */
    public final String f17433c;

    /* JADX INFO: renamed from: d */
    public final long f17434d;

    /* JADX INFO: renamed from: e */
    public final long f17435e;

    /* JADX INFO: renamed from: f */
    public final C5138F f17436f;

    public C5128D(C5198R0 c5198r0, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        C5138F c5138f;
        C20856m.m27424e(str2);
        C20856m.m27424e(str3);
        this.f17431a = str2;
        this.f17432b = str3;
        this.f17433c = TextUtils.isEmpty(str) ? null : str;
        this.f17434d = j10;
        this.f17435e = j11;
        if (j11 != 0 && j11 > j10) {
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(C5315m0.m7789m(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            c5138f = new C5138F(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    C5315m0 c5315m1 = c5198r0.f17828j;
                    C5198R0.m7584h(c5315m1);
                    c5315m1.f18224f.m7868b("Param name can't be null");
                    it.remove();
                } else {
                    C5331o4 c5331o4 = c5198r0.f17831x;
                    C5198R0.m7583g(c5331o4);
                    Object objM7911b0 = c5331o4.m7911b0(bundle2.get(next), next);
                    if (objM7911b0 == null) {
                        C5315m0 c5315m2 = c5198r0.f17828j;
                        C5198R0.m7584h(c5315m2);
                        c5315m2.f18227j.m7867a(c5198r0.f17832y.m7734f(next), "Param value can't be null");
                        it.remove();
                    } else {
                        C5331o4 c5331o5 = c5198r0.f17831x;
                        C5198R0.m7583g(c5331o5);
                        c5331o5.m7894E(bundle2, next, objM7911b0);
                    }
                }
            }
            c5138f = new C5138F(bundle2);
        }
        this.f17436f = c5138f;
    }

    /* JADX INFO: renamed from: a */
    public final C5128D m7424a(C5198R0 c5198r0, long j10) {
        return new C5128D(c5198r0, this.f17433c, this.f17431a, this.f17432b, this.f17434d, j10, this.f17436f);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17436f);
        StringBuilder sb2 = new StringBuilder("Event{appId='");
        sb2.append(this.f17431a);
        sb2.append("', name='");
        return C2212d.m3578e(sb2, this.f17432b, "', params=", strValueOf, "}");
    }

    public C5128D(C5198R0 c5198r0, String str, String str2, String str3, long j10, long j11, C5138F c5138f) {
        C20856m.m27424e(str2);
        C20856m.m27424e(str3);
        C20856m.m27427h(c5138f);
        this.f17431a = str2;
        this.f17432b = str3;
        this.f17433c = TextUtils.isEmpty(str) ? null : str;
        this.f17434d = j10;
        this.f17435e = j11;
        if (j11 != 0 && j11 > j10) {
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7869c("Event created with reverse previous/current timestamps. appId, name", C5315m0.m7789m(str2), C5315m0.m7789m(str3));
        }
        this.f17436f = c5138f;
    }
}
