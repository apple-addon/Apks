package p550ab;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ab.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC8471e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8471e[] $VALUES;
    public static final EnumC8471e follow;
    public static final EnumC8471e invite;
    public static final EnumC8471e removeFollowRequest;
    public static final EnumC8471e unblock;
    public static final EnumC8471e unfollow;

    static {
        EnumC8471e enumC8471e = new EnumC8471e("follow", 0);
        follow = enumC8471e;
        EnumC8471e enumC8471e2 = new EnumC8471e("unfollow", 1);
        unfollow = enumC8471e2;
        EnumC8471e enumC8471e3 = new EnumC8471e("removeFollowRequest", 2);
        removeFollowRequest = enumC8471e3;
        EnumC8471e enumC8471e4 = new EnumC8471e("unblock", 3);
        unblock = enumC8471e4;
        EnumC8471e enumC8471e5 = new EnumC8471e("invite", 4);
        invite = enumC8471e5;
        EnumC8471e[] enumC8471eArr = {enumC8471e, enumC8471e2, enumC8471e3, enumC8471e4, enumC8471e5};
        $VALUES = enumC8471eArr;
        $ENTRIES = C17167h0.m21477e(enumC8471eArr);
    }

    public EnumC8471e() {
        throw null;
    }

    public static EnumC8471e valueOf(String str) {
        return (EnumC8471e) Enum.valueOf(EnumC8471e.class, str);
    }

    public static EnumC8471e[] values() {
        return (EnumC8471e[]) $VALUES.clone();
    }
}
