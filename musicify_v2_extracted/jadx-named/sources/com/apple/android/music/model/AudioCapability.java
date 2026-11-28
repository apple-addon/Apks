package com.apple.android.music.model;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/model/AudioCapability;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Undefined", "DolbyAtmos", "Surround", "Lossless", "StereoLossy", "HiResLossless", "Spatial", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum AudioCapability {
    Undefined(0),
    DolbyAtmos(1),
    Surround(2),
    Lossless(4),
    StereoLossy(8),
    HiResLossless(16),
    Spatial(32);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
    private final int value;

    AudioCapability(int i10) {
        this.value = i10;
    }

    public static InterfaceC18961a<AudioCapability> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
