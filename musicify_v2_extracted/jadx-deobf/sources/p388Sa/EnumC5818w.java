package p388Sa;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Sa.w[], still in use, count: 1, list:
  (r0v1 Sa.w[]) from 0x0064: INVOKE (r0v1 Sa.w[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:101)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: Sa.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5818w {
    CHROMECAST_APP_ID(R.string.debug_chromecast, R.array.cast_application_id_keys, R.array.cast_application_id_values),
    ASSET_FLAVOR(R.string.debug_settings_asset_flavor_selection, R.array.asset_flavor_selection_entries, R.array.asset_flavor_selection_entries),
    PRESTO_APP_ID(R.string.debug_presto_package_name, R.array.presto_app_package_name_keys, R.array.presto_app_package_name_values),
    IDMS_ENV(R.string.debug_idms_env, R.array.idms_env_keys, R.array.idms_env_values),
    APNS_ENVIRONMENT(R.string.debug_apns_environment, R.array.apns_environment_keys, R.array.apns_environment_values);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int labelsRes;
    private final int titleRes;
    private final int valuesRes;

    static {
        $ENTRIES = C17167h0.m21477e(enumC5818wArr);
    }

    public EnumC5818w(int i10, int i11, int i12) {
        super(str, i);
        this.titleRes = i10;
        this.labelsRes = i11;
        this.valuesRes = i12;
    }

    public static EnumC5818w valueOf(String str) {
        return (EnumC5818w) Enum.valueOf(EnumC5818w.class, str);
    }

    public static EnumC5818w[] values() {
        return (EnumC5818w[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m8310a() {
        return this.labelsRes;
    }

    /* JADX INFO: renamed from: e */
    public final int m8311e() {
        return this.titleRes;
    }

    /* JADX INFO: renamed from: g */
    public final int m8312g() {
        return this.valuesRes;
    }
}
