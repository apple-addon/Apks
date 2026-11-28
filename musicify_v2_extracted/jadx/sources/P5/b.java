package P5;

import C4.f;
import M5.r;
import M5.s;
import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f15301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f15302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15303c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15304a;

        static {
            int[] iArr = new int[s.values().length];
            f15304a = iArr;
            try {
                iArr[s.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15304a[s.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15304a[s.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15304a[s.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15304a[s.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        r.b("SystemJobInfoConverter");
    }

    public b(Context context, f fVar, boolean z10) {
        this.f15302b = fVar;
        this.f15301a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f15303c = z10;
    }
}
