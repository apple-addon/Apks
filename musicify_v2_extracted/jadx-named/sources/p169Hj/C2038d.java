package p169Hj;

import android.view.View;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import com.google.android.gms.internal.play_billing.C17393X2;
import kotlin.jvm.internal.C19981l;
import p101Ed.InterfaceC1065g;
import p149Gj.C1710a;
import p149Gj.C1715f;
import p298O4.C4360Q;
import p298O4.C4390w;
import p371Re.InterfaceC5193Q;

/* JADX INFO: renamed from: Hj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2038d implements InterfaceC5193Q, InterfaceC1065g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6618a;

    public /* synthetic */ C2038d(int i10) {
        this.f6618a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C4390w m3383b(View view) {
        C19981l.m26525g(view, "<this>");
        return C4360Q.m6690a(view);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m3384c(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return false;
        }
        if (!(mediaEntity instanceof Concert)) {
            String title = mediaEntity.getTitle();
            return !(title == null || title.length() == 0);
        }
        Concert concert = (Concert) mediaEntity;
        String title2 = concert.getTitle();
        return (title2 == null || title2.length() == 0 || concert.getStartLocalDateTime() == null || concert.getZoneId() == null) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static final long m3385d(long j10) {
        if (j10 < 0) {
            int i10 = C2035a.f6615d;
            return C2035a.f6614c;
        }
        int i11 = C2035a.f6615d;
        return C2035a.f6613b;
    }

    /* JADX INFO: renamed from: e */
    public static final long m3386e(long j10, long j11, EnumC2037c enumC2037c) {
        long j12 = j10 - j11;
        if (((j12 ^ j10) & (~(j12 ^ j11))) >= 0) {
            return C1710a.m2908v(j12, enumC2037c);
        }
        EnumC2037c enumC2037c2 = EnumC2037c.MILLISECONDS;
        if (enumC2037c.compareTo(enumC2037c2) >= 0) {
            return C2035a.m3381v(m3385d(j12));
        }
        long jM2921g = C1715f.m2921g(1L, enumC2037c2, enumC2037c);
        long j13 = (j10 / jM2921g) - (j11 / jM2921g);
        long j14 = (j10 % jM2921g) - (j11 % jM2921g);
        int i10 = C2035a.f6615d;
        return C2035a.m3378s(C1710a.m2908v(j13, enumC2037c2), C1710a.m2908v(j14, enumC2037c));
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f6618a) {
            case 2:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21020h());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20888B());
        }
    }

    @Override // p101Ed.InterfaceC1065g
    public Object apply(Object obj) {
        return ((C17393X2) obj).m21833b();
    }
}
