package com.apple.android.music.mediaapi.models;

import ek.b;
import fk.k0;
import fk.o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/mediaapi/models/Ticket;", "Ljava/io/Serializable;", "", "vendor", "url", "Lcom/apple/android/music/mediaapi/models/DataProvider;", "dataProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/DataProvider;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/DataProvider;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Ticket;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getVendor", "()Ljava/lang/String;", "getUrl", "Lcom/apple/android/music/mediaapi/models/DataProvider;", "getDataProvider", "()Lcom/apple/android/music/mediaapi/models/DataProvider;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Ticket implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DataProvider dataProvider;
    private final String url;
    private final String vendor;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Ticket$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Ticket;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<Ticket> serializer() {
            return Ticket$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public Ticket() {
        this((String) null, (String) null, (DataProvider) null, 7, (C5263g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Ticket self, b output, e serialDesc) {
        if (output.u0(serialDesc) || self.vendor != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.vendor);
        }
        if (output.u0(serialDesc) || self.url != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.url);
        }
        if (!output.u0(serialDesc) && self.dataProvider == null) {
            return;
        }
        output.Z(serialDesc, 2, DataProvider$$serializer.INSTANCE, self.dataProvider);
    }

    public final DataProvider getDataProvider() {
        return this.dataProvider;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVendor() {
        return this.vendor;
    }

    public /* synthetic */ Ticket(int i10, String str, String str2, DataProvider dataProvider, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.vendor = null;
        } else {
            this.vendor = str;
        }
        if ((i10 & 2) == 0) {
            this.url = null;
        } else {
            this.url = str2;
        }
        if ((i10 & 4) == 0) {
            this.dataProvider = null;
        } else {
            this.dataProvider = dataProvider;
        }
    }

    public Ticket(String str, String str2, DataProvider dataProvider) {
        this.vendor = str;
        this.url = str2;
        this.dataProvider = dataProvider;
    }

    public /* synthetic */ Ticket(String str, String str2, DataProvider dataProvider, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : dataProvider);
    }
}
