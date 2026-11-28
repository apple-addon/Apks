package Ye;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f26974a = null;

    static {
            r0 = 16843848(0x1010448, float:2.369663E-38)
            int[] r0 = new int[]{r0}
            Ye.h.f26974a = r0
            return
    }

    public static void a(com.google.android.material.appbar.AppBarLayout r11, float r12) {
            android.content.res.Resources r0 = r11.getResources()
            r1 = 2131427330(0x7f0b0002, float:1.8476273E38)
            int r0 = r0.getInteger(r1)
            android.animation.StateListAnimator r1 = new android.animation.StateListAnimator
            r1.<init>()
            r2 = 16842910(0x101009e, float:2.3694E-38)
            r3 = 2130969910(0x7f040536, float:1.7548515E38)
            r4 = -2130969911(0xffffffff80fbfac9, float:-2.3140674E-38)
            int[] r3 = new int[]{r2, r3, r4}
            r4 = 0
            r5 = 1
            float[] r6 = new float[r5]
            r7 = 0
            r6[r7] = r4
            java.lang.String r8 = "elevation"
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r11, r8, r6)
            long r9 = (long) r0
            android.animation.ObjectAnimator r0 = r6.setDuration(r9)
            r1.addState(r3, r0)
            int[] r0 = new int[]{r2}
            float[] r2 = new float[r5]
            r2[r7] = r12
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofFloat(r11, r8, r2)
            android.animation.ObjectAnimator r12 = r12.setDuration(r9)
            r1.addState(r0, r12)
            int[] r12 = new int[r7]
            float[] r0 = new float[r5]
            r0[r7] = r4
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r11, r8, r0)
            r2 = 0
            android.animation.ObjectAnimator r0 = r0.setDuration(r2)
            r1.addState(r12, r0)
            r11.setStateListAnimator(r1)
            return
    }
}
