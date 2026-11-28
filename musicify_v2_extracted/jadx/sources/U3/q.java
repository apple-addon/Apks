package U3;

import C3.C1005x;
import java.util.List;
import p509z3.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface q extends u {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N f22040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22041b;

        public a(N n10, int[] iArr) {
            if (iArr.length == 0) {
                C1005x.e("Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f22040a = n10;
            this.f22041b = iArr;
        }
    }

    boolean a(int i10, long j10);

    void b(long j10, long j11, long j12, List<? extends S3.d> list, S3.e[] eVarArr);

    boolean c(int i10, long j10);

    default boolean d(long j10, S3.b bVar, List<? extends S3.d> list) {
        return false;
    }

    void disable();

    void enable();

    int evaluateQueueSize(long j10, List<? extends S3.d> list);

    p509z3.r getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    void onPlaybackSpeed(float f10);

    default void f() {
    }

    default void onDiscontinuity() {
    }

    default void e(boolean z10) {
    }
}
