package com.apple.android.music.storeapi.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u0016\u0010\b\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\fJ\u0016\u0010\b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\rJ\u0016\u0010\b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/AccountFlags;", "", "flagsContainer", "", "", "<init>", "(Ljava/util/Map;)V", "flags", "getFlag", "name", "defaultValue", "", "", "", "", "hasFlag", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountFlags {
    public static final String FlagAutoPlay = "autoPlay";
    private Map<String, ? extends Object> flags;

    public AccountFlags(Map<String, ? extends Object> flagsContainer) {
        C19981l.m26525g(flagsContainer, "flagsContainer");
        this.flags = flagsContainer;
    }

    public final String getFlag(String name, String defaultValue) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(defaultValue, "defaultValue");
        Map<String, ? extends Object> map = this.flags;
        if (map == null) {
            C19981l.m26531m("flags");
            throw null;
        }
        Object obj = map.get(name);
        if (obj == null) {
            obj = defaultValue;
        }
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? defaultValue : str;
    }

    public final boolean hasFlag(String name) {
        C19981l.m26525g(name, "name");
        Map<String, ? extends Object> map = this.flags;
        if (map != null) {
            return map.containsKey(name);
        }
        C19981l.m26531m("flags");
        throw null;
    }

    public final boolean getFlag(String name, boolean defaultValue) {
        C19981l.m26525g(name, "name");
        Map<String, ? extends Object> map = this.flags;
        if (map == null) {
            C19981l.m26531m("flags");
            throw null;
        }
        Object objValueOf = map.get(name);
        if (objValueOf == null) {
            objValueOf = Boolean.valueOf(defaultValue);
        }
        Boolean bool = objValueOf instanceof Boolean ? (Boolean) objValueOf : null;
        return bool != null ? bool.booleanValue() : defaultValue;
    }

    public final int getFlag(String name, int defaultValue) {
        C19981l.m26525g(name, "name");
        Map<String, ? extends Object> map = this.flags;
        if (map == null) {
            C19981l.m26531m("flags");
            throw null;
        }
        Object objValueOf = map.get(name);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(defaultValue);
        }
        Integer num = objValueOf instanceof Integer ? (Integer) objValueOf : null;
        return num != null ? num.intValue() : defaultValue;
    }

    public final long getFlag(String name, long defaultValue) {
        C19981l.m26525g(name, "name");
        Map<String, ? extends Object> map = this.flags;
        if (map == null) {
            C19981l.m26531m("flags");
            throw null;
        }
        Object objValueOf = map.get(name);
        if (objValueOf == null) {
            objValueOf = Long.valueOf(defaultValue);
        }
        Long l = objValueOf instanceof Long ? (Long) objValueOf : null;
        return l != null ? l.longValue() : defaultValue;
    }

    public final double getFlag(String name, double defaultValue) {
        C19981l.m26525g(name, "name");
        Map<String, ? extends Object> map = this.flags;
        if (map == null) {
            C19981l.m26531m("flags");
            throw null;
        }
        Object objValueOf = map.get(name);
        if (objValueOf == null) {
            objValueOf = Double.valueOf(defaultValue);
        }
        Double d10 = objValueOf instanceof Double ? (Double) objValueOf : null;
        return d10 != null ? d10.doubleValue() : defaultValue;
    }
}
