package Hj;

import Ed.g;
import Gj.C1149a;
import O4.C1812w;
import Re.Q;
import android.view.View;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import com.google.android.gms.internal.play_billing.X2;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Q, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6554a;

    public /* synthetic */ d(int i10) {
        this.f6554a = i10;
    }

    public static final C1812w b(View view) {
        l.g(view, "<this>");
        return O4.Q.a(view);
    }

    public static final boolean c(MediaEntity mediaEntity) {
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

    public static final long d(long j10) {
        if (j10 < 0) {
            int i10 = a.f6551d;
            return a.f6550c;
        }
        int i11 = a.f6551d;
        return a.f6549b;
    }

    public static final long e(long j10, long j11, c cVar) {
        long j12 = j10 - j11;
        if (((j12 ^ j10) & (~(j12 ^ j11))) >= 0) {
            return C1149a.v(j12, cVar);
        }
        c cVar2 = c.MILLISECONDS;
        if (cVar.compareTo(cVar2) >= 0) {
            return a.v(d(j12));
        }
        long jG = Gj.f.g(1L, cVar2, cVar);
        long j13 = (j10 / jG) - (j11 / jG);
        long j14 = (j10 % jG) - (j11 % jG);
        int i10 = a.f6551d;
        return a.s(C1149a.v(j13, cVar2), C1149a.v(j14, cVar));
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f6554a) {
            case 2:
                return Boolean.valueOf(((P5) L5.f53551b.get()).h());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).B());
        }
    }

    @Override // Ed.g
    public Object apply(Object obj) {
        return ((X2) obj).b();
    }
}
