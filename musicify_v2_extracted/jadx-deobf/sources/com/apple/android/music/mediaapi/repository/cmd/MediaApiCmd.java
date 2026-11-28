package com.apple.android.music.mediaapi.repository.cmd;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;", "", "cmdType", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;", "<init>", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;)V", "getCmdType", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;", "CmdType", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class MediaApiCmd {
    private final CmdType cmdType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "QUERY", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum CmdType {
        QUERY(1);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        CmdType(int i10) {
        }

        public static InterfaceC18961a<CmdType> getEntries() {
            return $ENTRIES;
        }
    }

    public MediaApiCmd(CmdType cmdType) {
        C19981l.m26525g(cmdType, "cmdType");
        this.cmdType = cmdType;
    }

    public final CmdType getCmdType() {
        return this.cmdType;
    }
}
