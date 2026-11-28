package p828q7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC21868l {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21868l[] $VALUES;
    public static final EnumC21868l DESELECT_ALL;
    public static final EnumC21868l NONE;
    public static final EnumC21868l SELECT_ALL;

    static {
        EnumC21868l enumC21868l = new EnumC21868l("SELECT_ALL", 0);
        SELECT_ALL = enumC21868l;
        EnumC21868l enumC21868l2 = new EnumC21868l("DESELECT_ALL", 1);
        DESELECT_ALL = enumC21868l2;
        EnumC21868l enumC21868l3 = new EnumC21868l("NONE", 2);
        NONE = enumC21868l3;
        EnumC21868l[] enumC21868lArr = {enumC21868l, enumC21868l2, enumC21868l3};
        $VALUES = enumC21868lArr;
        $ENTRIES = C17167h0.m21477e(enumC21868lArr);
    }

    public EnumC21868l() {
        throw null;
    }

    public static EnumC21868l valueOf(String str) {
        return (EnumC21868l) Enum.valueOf(EnumC21868l.class, str);
    }

    public static EnumC21868l[] values() {
        return (EnumC21868l[]) $VALUES.clone();
    }
}
