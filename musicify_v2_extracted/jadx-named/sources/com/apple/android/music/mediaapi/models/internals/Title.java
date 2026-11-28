package com.apple.android.music.mediaapi.models.internals;

import dk.C18180h;
import dk.InterfaceC18177e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title;", "Ljava/io/Serializable;", "stringForDisplay", "", "<init>", "(Ljava/lang/String;)V", "getStringForDisplay", "()Ljava/lang/String;", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h(with = Companion.TitleSerializer.class)
public final class Title implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String stringForDisplay;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Title;", "serializer", "()Lbk/c;", "TitleSerializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title$Companion$TitleSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Title;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Title;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Title;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class TitleSerializer implements InterfaceC10091c<Title> {
            public static final TitleSerializer INSTANCE = new TitleSerializer();
            private static final InterfaceC18177e descriptor = C18180h.m24205b("Title", new InterfaceC18177e[0]);

            private TitleSerializer() {
            }

            @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
            public InterfaceC18177e getDescriptor() {
                return descriptor;
            }

            @Override // p569bk.InterfaceC10090b
            public Title deserialize(InterfaceC18340c decoder) {
                C19981l.m26525g(decoder, "decoder");
                InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
                if (interfaceC18816k == null) {
                    throw new C10097i("Expected JSON decoder");
                }
                AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
                if (abstractC18817lMo25057A instanceof AbstractC18803B) {
                    return new Title(((AbstractC18803B) abstractC18817lMo25057A).mo25048d());
                }
                if (!(abstractC18817lMo25057A instanceof C18830y)) {
                    throw new C10097i("Expected string or object");
                }
                AbstractC18817l abstractC18817l = (AbstractC18817l) C18818m.m25069k(abstractC18817lMo25057A).get("stringForDisplay");
                return new Title(abstractC18817l != null ? C18818m.m25070l(abstractC18817l).mo25048d() : null);
            }

            @Override // p569bk.InterfaceC10098j
            public void serialize(InterfaceC18341d encoder, Title value) {
                C19981l.m26525g(encoder, "encoder");
                C19981l.m26525g(value, "value");
                InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
                if (interfaceC18821p == null) {
                    throw new C10097i("Expected JSON encoder");
                }
                String stringForDisplay = value.getStringForDisplay();
                if (stringForDisplay != null) {
                    interfaceC18821p.mo3426D0(stringForDisplay);
                }
            }
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Title> serializer() {
            return TitleSerializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Title(String str) {
        this.stringForDisplay = str;
    }

    public final String getStringForDisplay() {
        return this.stringForDisplay;
    }
}
