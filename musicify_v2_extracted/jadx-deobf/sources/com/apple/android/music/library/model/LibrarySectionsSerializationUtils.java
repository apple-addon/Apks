package com.apple.android.music.library.model;

import android.util.Pair;
import bi.C10077p;
import dk.AbstractC18176d;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18585y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0706o;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u001a\u0010\u0010\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\fJ-\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils;", "", "<init>", "()V", "", "jsonString", "", "Lcom/apple/android/music/library/model/LibrarySections;", "deserializeLibrarySections", "(Ljava/lang/String;)Ljava/util/List;", "sections", "serializeLibrarySections", "(Ljava/util/List;)Ljava/lang/String;", "Landroid/util/Pair;", "", "", "positions", "serializeSectionPositions", "deserializeSectionPositions", "TAG", "Ljava/lang/String;", "Lgk/c;", "json", "Lgk/c;", "LibrarySectionsSerializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibrarySectionsSerializationUtils {
    public static final LibrarySectionsSerializationUtils INSTANCE = new LibrarySectionsSerializationUtils();
    private static final String TAG = "LibrarySectionsSerializationUtils";
    private static final AbstractC18808c json = C18824s.m25077a(new C0706o(4));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;", "Lbk/c;", "Lcom/apple/android/music/library/model/LibrarySections;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/library/model/LibrarySections;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/library/model/LibrarySections;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class LibrarySectionsSerializer implements InterfaceC10091c<LibrarySections> {
        public static final LibrarySectionsSerializer INSTANCE = new LibrarySectionsSerializer();
        private static final InterfaceC18177e descriptor = C18180h.m24204a("LibrarySections", AbstractC18176d.i.f58471a);
        public static final int $stable = 8;

        private LibrarySectionsSerializer() {
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10090b
        public LibrarySections deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            return LibrarySections.valueOf(decoder.mo1954p0());
        }

        @Override // p569bk.InterfaceC10098j
        public void serialize(InterfaceC18341d encoder, LibrarySections value) {
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            encoder.mo3426D0(value.name());
        }
    }

    private LibrarySectionsSerializationUtils() {
    }

    public static final List<LibrarySections> deserializeLibrarySections(String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        try {
            AbstractC18808c abstractC18808c = json;
            abstractC18808c.getClass();
            return (List) abstractC18808c.m25051b(new C18545e(new C18585y("com.apple.android.music.library.model.LibrarySections", LibrarySections.values())), jsonString);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final List<Pair<Integer, Boolean>> deserializeSectionPositions(String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        try {
            AbstractC18808c abstractC18808c = json;
            abstractC18808c.getClass();
            List<SectionPosition> list = (List) abstractC18808c.m25051b(new C18545e(SectionPosition.INSTANCE.serializer()), jsonString);
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            for (SectionPosition sectionPosition : list) {
                arrayList.add(new Pair(Integer.valueOf(sectionPosition.getPosition()), Boolean.valueOf(sectionPosition.getEnabled())));
            }
            return arrayList;
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60473d = true;
        Json.f60474e = false;
        Json.f60476g = true;
        return Unit.f64582a;
    }

    public static final String serializeLibrarySections(List<? extends LibrarySections> sections) {
        if (sections == null) {
            return null;
        }
        try {
            AbstractC18808c abstractC18808c = json;
            abstractC18808c.getClass();
            return abstractC18808c.m25053d(new C18545e(new C18585y("com.apple.android.music.library.model.LibrarySections", LibrarySections.values())), sections);
        } catch (Exception e10) {
            sections.size();
            e10.toString();
            return null;
        }
    }

    public static final String serializeSectionPositions(List<? extends Pair<Integer, Boolean>> positions) {
        if (positions == null) {
            return null;
        }
        try {
            List<? extends Pair<Integer, Boolean>> list = positions;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object first = pair.first;
                C19981l.m26524f(first, "first");
                int iIntValue = ((Number) first).intValue();
                Object second = pair.second;
                C19981l.m26524f(second, "second");
                arrayList.add(new SectionPosition(iIntValue, ((Boolean) second).booleanValue()));
            }
            AbstractC18808c abstractC18808c = json;
            abstractC18808c.getClass();
            return abstractC18808c.m25053d(new C18545e(SectionPosition.INSTANCE.serializer()), arrayList);
        } catch (Exception e10) {
            positions.size();
            e10.toString();
            return null;
        }
    }
}
