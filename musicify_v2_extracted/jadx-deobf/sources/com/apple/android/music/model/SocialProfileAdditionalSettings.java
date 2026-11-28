package com.apple.android.music.model;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.gson.annotations.Expose;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B#\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "", "<init>", "()V", "", "seen0", "", PersonalSocialProfile.Attribute.HIDE_LISTENING_TO, "Lfk/k0;", "serializationConstructorMarker", "(IZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;Lek/b;Ldk/e;)V", "write$Self", "isHideListeningTo", "()Z", "setHideListeningTo", "(Z)V", "Z", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class SocialProfileAdditionalSettings {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Expose
    public boolean hideListeningTo;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SocialProfileAdditionalSettings> serializer() {
            return SocialProfileAdditionalSettings$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public SocialProfileAdditionalSettings() {
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(SocialProfileAdditionalSettings self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.hideListeningTo) {
            output.mo3462y(serialDesc, 0, self.hideListeningTo);
        }
    }

    /* JADX INFO: renamed from: isHideListeningTo, reason: from getter */
    public final boolean getHideListeningTo() {
        return this.hideListeningTo;
    }

    public final void setHideListeningTo(boolean hideListeningTo) {
        this.hideListeningTo = hideListeningTo;
    }

    public /* synthetic */ SocialProfileAdditionalSettings(int i10, boolean z10, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.hideListeningTo = false;
        } else {
            this.hideListeningTo = z10;
        }
    }
}
