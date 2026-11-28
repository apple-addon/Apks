package com.apple.android.music.mediaapi.models.internals;

import ek.d;
import gk.B;
import gk.k;
import gk.m;
import gk.p;
import gk.y;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;
import p044bk.i;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title;", "Ljava/io/Serializable;", "stringForDisplay", "", "<init>", "(Ljava/lang/String;)V", "getStringForDisplay", "()Ljava/lang/String;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h(with = Companion.TitleSerializer.class)
public final class Title implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String stringForDisplay;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Title;", "serializer", "()Lbk/c;", "TitleSerializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title$Companion$TitleSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Title;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Title;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Title;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class TitleSerializer implements c<Title> {
            public static final TitleSerializer INSTANCE = new TitleSerializer();
            private static final e descriptor = p088dk.h.b("Title", new e[0]);

            private TitleSerializer() {
            }

            @Override // p044bk.j, p044bk.b
            public e getDescriptor() {
                return descriptor;
            }

            @Override // p044bk.b
            public Title deserialize(ek.c decoder) {
                l.g(decoder, "decoder");
                k kVar = decoder instanceof k ? (k) decoder : null;
                if (kVar == null) {
                    throw new i("Expected JSON decoder");
                }
                gk.l lVarA = kVar.A();
                if (lVarA instanceof B) {
                    return new Title(((B) lVarA).d());
                }
                if (!(lVarA instanceof y)) {
                    throw new i("Expected string or object");
                }
                gk.l lVar = (gk.l) m.k(lVarA).get("stringForDisplay");
                return new Title(lVar != null ? m.l(lVar).d() : null);
            }

            @Override // p044bk.j
            public void serialize(d encoder, Title value) {
                l.g(encoder, "encoder");
                l.g(value, "value");
                p pVar = encoder instanceof p ? (p) encoder : null;
                if (pVar == null) {
                    throw new i("Expected JSON encoder");
                }
                String stringForDisplay = value.getStringForDisplay();
                if (stringForDisplay != null) {
                    pVar.D0(stringForDisplay);
                }
            }
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final c<Title> serializer() {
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
