package p320P5;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import p048C4.C0558f;
import p258M5.AbstractC3639r;
import p258M5.EnumC3640s;

/* JADX INFO: renamed from: P5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4581b {

    /* JADX INFO: renamed from: a */
    public final ComponentName f15490a;

    /* JADX INFO: renamed from: b */
    public final C0558f f15491b;

    /* JADX INFO: renamed from: c */
    public final boolean f15492c;

    /* JADX INFO: renamed from: P5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15493a;

        static {
            int[] iArr = new int[EnumC3640s.values().length];
            f15493a = iArr;
            try {
                iArr[EnumC3640s.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15493a[EnumC3640s.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15493a[EnumC3640s.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15493a[EnumC3640s.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15493a[EnumC3640s.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        AbstractC3639r.m5644b("SystemJobInfoConverter");
    }

    public C4581b(Context context, C0558f c0558f, boolean z10) {
        this.f15491b = c0558f;
        this.f15490a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f15492c = z10;
    }
}
