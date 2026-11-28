package pa;

import ai.C8541r;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageType;
import com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf;
import com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt;
import com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufKt;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.UserIdentityProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1715f;
import p149Gj.C1732w;
import p292Nj.InterfaceC4066N;
import p507Y9.C7954e;
import p902ui.C23533d;
import p902ui.C23539j;
import sa.C23137e;
import sa.C23138f;

/* JADX INFO: renamed from: pa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21549d {

    /* JADX INFO: renamed from: a */
    public final C23138f f69909a;

    /* JADX INFO: renamed from: b */
    public final String f69910b = C21549d.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public PlaybackQueueProtobuf f69911c = PlaybackQueueProtobuf.newBuilder().build();

    /* JADX INFO: renamed from: d */
    public final ArrayList f69912d = new ArrayList();

    public C21549d(C23138f c23138f, C7954e c7954e) {
        this.f69909a = c23138f;
    }

    /* JADX INFO: renamed from: b */
    public static void m28239b(String str, PlaybackQueueProtobuf queue) {
        C19981l.m26525g(queue, "queue");
        queue.getContentItemCount();
        List<ContentItemProtobuf> contentItemList = queue.getContentItemList();
        C19981l.m26524f(contentItemList, "getContentItemList(...)");
        for (ContentItemProtobuf contentItemProtobuf : contentItemList) {
            contentItemProtobuf.getIdentifier();
            contentItemProtobuf.getMetadata().getTitle();
            contentItemProtobuf.getMetadata().getSubtitle();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28240a(ContentItemProtobuf contentItemProtobuf) {
        Object next;
        String identifier;
        String identifier2;
        contentItemProtobuf.getIdentifier();
        List<ContentItemProtobuf> contentItemList = this.f69911c.getContentItemList();
        C19981l.m26524f(contentItemList, "getContentItemList(...)");
        Iterator<T> it = contentItemList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            identifier = ((ContentItemProtobuf) next).getIdentifier();
            identifier2 = contentItemProtobuf.getIdentifier();
            C19981l.m26524f(identifier2, "getIdentifier(...)");
        } while (identifier.compareTo(identifier2) != 0);
        ContentItemProtobuf contentItemProtobuf2 = (ContentItemProtobuf) next;
        int iIndexOf = this.f69911c.getContentItemList().indexOf(contentItemProtobuf2);
        if (contentItemProtobuf2 != null) {
            contentItemProtobuf2.getIdentifier();
            this.f69911c = this.f69911c.toBuilder().setContentItem(iIndexOf, contentItemProtobuf2.toBuilder().mergeFrom(contentItemProtobuf).build()).build();
        } else {
            contentItemProtobuf.getIdentifier();
            synchronized (this) {
                this.f69912d.add(contentItemProtobuf);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:29:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x014d, code lost:
    
        if (r0 == r3) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x014d -> B:13:0x0043). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m28241c(int i10, boolean z10, boolean z11, ArrayList arrayList, AbstractC18775c abstractC18775c) {
        C21548c c21548c;
        C21549d c21549d;
        PlaybackQueueProtobuf.Builder builderNewBuilder;
        int i11;
        int i12;
        int i13;
        PlaybackQueueProtobuf.Builder builder;
        C21548c c21548c2;
        int i14;
        boolean z12;
        boolean z13;
        List list;
        C21549d c21549d2;
        List list2;
        PlaybackQueueProtobuf.Builder builder2;
        boolean z14;
        boolean z15;
        int i15;
        int i16;
        int i17;
        int i18;
        PlaybackQueueRequestProtobufKt.Dsl dsl_create;
        Object objM2928n;
        if (abstractC18775c instanceof C21548c) {
            c21548c = (C21548c) abstractC18775c;
            int i19 = c21548c.f69908x;
            if ((i19 & Integer.MIN_VALUE) != 0) {
                c21548c.f69908x = i19 - Integer.MIN_VALUE;
                c21549d = this;
            } else {
                c21549d = this;
                c21548c = new C21548c(c21549d, abstractC18775c);
            }
        } else {
            c21549d = this;
            c21548c = new C21548c(c21549d, abstractC18775c);
        }
        Object objMo6171l = c21548c.f69906k;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i20 = c21548c.f69908x;
        boolean z16 = true;
        if (i20 != 0) {
            if (i20 == 1) {
                i18 = c21548c.f69905j;
                i17 = c21548c.f69904h;
                i16 = c21548c.f69903g;
                i15 = c21548c.f69902f;
                z15 = c21548c.f69901e;
                z14 = c21548c.f69900d;
                builder2 = c21548c.f69899c;
                list2 = c21548c.f69898b;
                c21549d2 = c21548c.f69897a;
                C8541r.m11034b(objMo6171l);
                c21548c.f69897a = c21549d2;
                c21548c.f69898b = list2;
                c21548c.f69899c = builder2;
                c21548c.f69900d = z14;
                c21548c.f69901e = z15;
                c21548c.f69902f = i15;
                c21548c.f69903g = i16;
                c21548c.f69904h = i17;
                c21548c.f69905j = i18;
                c21548c.f69908x = 2;
                objMo6171l = ((InterfaceC4066N) objMo6171l).mo6171l(c21548c);
            } else {
                if (i20 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i18 = c21548c.f69905j;
                i17 = c21548c.f69904h;
                i16 = c21548c.f69903g;
                i15 = c21548c.f69902f;
                z15 = c21548c.f69901e;
                z14 = c21548c.f69900d;
                builder2 = c21548c.f69899c;
                list2 = c21548c.f69898b;
                c21549d2 = c21548c.f69897a;
                C8541r.m11034b(objMo6171l);
            }
            int i21 = i15;
            c21548c2 = c21548c;
            z13 = z15;
            i14 = i18;
            c21549d = c21549d2;
            int i22 = i17;
            list = list2;
            PlaybackQueueProtobuf.Builder builder3 = builder2;
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf = (MediaRemoteMessageProtobuf) objMo6171l;
            String str = c21549d.f69910b;
            builder3.getContentItemList().size();
            mediaRemoteMessageProtobuf.getSetStateMessage().getPlaybackQueue().getContentItemCount();
            mediaRemoteMessageProtobuf.getSetStateMessage().getPlaybackQueue().getQueueIdentifier();
            builderNewBuilder = builder3.mergeFrom(mediaRemoteMessageProtobuf.getSetStateMessage().getPlaybackQueue());
            if (builderNewBuilder.getContentItemList().size() >= i21 && i16 != i22) {
                int i23 = i16 + i14;
                builder = builderNewBuilder;
                z12 = z14;
                i11 = i21;
                i12 = i23;
                i13 = i22;
                MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
                MediaRemoteMessageProtobuf.Builder builderNewBuilder2 = MediaRemoteMessageProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder2, "newBuilder(...)");
                MediaRemoteMessageProtobufKt.Dsl dsl_create2 = companion._create(builderNewBuilder2);
                dsl_create2.setType(MediaRemoteMessageType.MediaRemoteMessageType_PlaybackQueueRequest);
                PlaybackQueueRequestProtobufKt.Dsl.Companion companion2 = PlaybackQueueRequestProtobufKt.Dsl.INSTANCE;
                PlaybackQueueRequestProtobuf.Builder builderNewBuilder3 = PlaybackQueueRequestProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder3, "newBuilder(...)");
                dsl_create = companion2._create(builderNewBuilder3);
                dsl_create.setLocation(i12);
                dsl_create.setLength(i11);
                dsl_create.setIncludeMetadata(z12);
                dsl_create.setIncludeParticipants(z13);
                dsl_create.setIncludeAvailableArtworkFormats(z16);
                if (list != null) {
                    dsl_create.addAllContentItemIdentifiers(dsl_create.getContentItemIdentifiers(), list);
                }
                NowPlayingPlayerPathProtobufKt.Dsl.Companion companion3 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
                NowPlayingPlayerPathProtobuf.Builder builderNewBuilder4 = NowPlayingPlayerPathProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder4, "newBuilder(...)");
                NowPlayingPlayerPathProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder4);
                dsl_create3.setClient(C23137e.m29442a());
                dsl_create.setPlayerPath(dsl_create3._build());
                dsl_create2.setPlaybackQueueRequest(dsl_create._build());
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf_build = dsl_create2._build();
                c21548c2.f69897a = c21549d;
                c21548c2.f69898b = list;
                c21548c2.f69899c = builder;
                c21548c2.f69900d = z12;
                c21548c2.f69901e = z13;
                c21548c2.f69902f = i11;
                c21548c2.f69903g = i12;
                c21548c2.f69904h = i13;
                c21548c2.f69905j = i14;
                z16 = true;
                c21548c2.f69908x = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobuf_build, c21549d.f69909a, c21548c2);
                if (objM2928n != enumC18475a) {
                    int i24 = i13;
                    list2 = list;
                    i17 = i24;
                    int i25 = i12;
                    builder2 = builder;
                    i16 = i25;
                    c21549d2 = c21549d;
                    i18 = i14;
                    z15 = z13;
                    c21548c = c21548c2;
                    i15 = i11;
                    z14 = z12;
                    objMo6171l = objM2928n;
                    c21548c.f69897a = c21549d2;
                    c21548c.f69898b = list2;
                    c21548c.f69899c = builder2;
                    c21548c.f69900d = z14;
                    c21548c.f69901e = z15;
                    c21548c.f69902f = i15;
                    c21548c.f69903g = i16;
                    c21548c.f69904h = i17;
                    c21548c.f69905j = i18;
                    c21548c.f69908x = 2;
                    objMo6171l = ((InterfaceC4066N) objMo6171l).mo6171l(c21548c);
                }
                return enumC18475a;
            }
        } else {
            C8541r.m11034b(objMo6171l);
            builderNewBuilder = PlaybackQueueProtobuf.newBuilder();
            C23533d c23533dM29865m = C23539j.m29865m(50, C23539j.m29866n(0, i10));
            int i26 = c23533dM29865m.f78732a;
            int i27 = c23533dM29865m.f78733b;
            int i28 = c23533dM29865m.f78734c;
            if ((i28 > 0 && i26 <= i27) || (i28 < 0 && i27 <= i26)) {
                i11 = 50;
                i12 = i26;
                i13 = i27;
                builder = builderNewBuilder;
                c21548c2 = c21548c;
                i14 = i28;
                z12 = z10;
                z13 = z11;
                list = arrayList;
                MediaRemoteMessageProtobufKt.Dsl.Companion companion4 = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
                MediaRemoteMessageProtobuf.Builder builderNewBuilder5 = MediaRemoteMessageProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder5, "newBuilder(...)");
                MediaRemoteMessageProtobufKt.Dsl dsl_create4 = companion4._create(builderNewBuilder5);
                dsl_create4.setType(MediaRemoteMessageType.MediaRemoteMessageType_PlaybackQueueRequest);
                PlaybackQueueRequestProtobufKt.Dsl.Companion companion5 = PlaybackQueueRequestProtobufKt.Dsl.INSTANCE;
                PlaybackQueueRequestProtobuf.Builder builderNewBuilder6 = PlaybackQueueRequestProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder6, "newBuilder(...)");
                dsl_create = companion5._create(builderNewBuilder6);
                dsl_create.setLocation(i12);
                dsl_create.setLength(i11);
                dsl_create.setIncludeMetadata(z12);
                dsl_create.setIncludeParticipants(z13);
                dsl_create.setIncludeAvailableArtworkFormats(z16);
                if (list != null) {
                    dsl_create.addAllContentItemIdentifiers(dsl_create.getContentItemIdentifiers(), list);
                }
                NowPlayingPlayerPathProtobufKt.Dsl.Companion companion6 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
                NowPlayingPlayerPathProtobuf.Builder builderNewBuilder7 = NowPlayingPlayerPathProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder7, "newBuilder(...)");
                NowPlayingPlayerPathProtobufKt.Dsl dsl_create5 = companion6._create(builderNewBuilder7);
                dsl_create5.setClient(C23137e.m29442a());
                dsl_create.setPlayerPath(dsl_create5._build());
                dsl_create4.setPlaybackQueueRequest(dsl_create._build());
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf_build2 = dsl_create4._build();
                c21548c2.f69897a = c21549d;
                c21548c2.f69898b = list;
                c21548c2.f69899c = builder;
                c21548c2.f69900d = z12;
                c21548c2.f69901e = z13;
                c21548c2.f69902f = i11;
                c21548c2.f69903g = i12;
                c21548c2.f69904h = i13;
                c21548c2.f69905j = i14;
                z16 = true;
                c21548c2.f69908x = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobuf_build2, c21549d.f69909a, c21548c2);
                if (objM2928n != enumC18475a) {
                    int i29 = i13;
                    list2 = list;
                    i17 = i29;
                    int i210 = i12;
                    builder2 = builder;
                    i16 = i210;
                    c21549d2 = c21549d;
                    i18 = i14;
                    z15 = z13;
                    c21548c = c21548c2;
                    i15 = i11;
                    z14 = z12;
                    objMo6171l = objM2928n;
                    c21548c.f69897a = c21549d2;
                    c21548c.f69898b = list2;
                    c21548c.f69899c = builder2;
                    c21548c.f69900d = z14;
                    c21548c.f69901e = z15;
                    c21548c.f69902f = i15;
                    c21548c.f69903g = i16;
                    c21548c.f69904h = i17;
                    c21548c.f69905j = i18;
                    c21548c.f69908x = 2;
                    objMo6171l = ((InterfaceC4066N) objMo6171l).mo6171l(c21548c);
                }
                return enumC18475a;
            }
        }
        builderNewBuilder.getContentItemCount();
        builderNewBuilder.getQueueIdentifier();
        PlaybackQueueProtobuf playbackQueueProtobufBuild = builderNewBuilder.build();
        C19981l.m26524f(playbackQueueProtobufBuild, "build(...)");
        return playbackQueueProtobufBuild;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf] */
    /* JADX WARN: Type inference failed for: r4v12, types: [T, com.apple.android.music.remoteclient.generated.ContentItemProtobuf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public final Object m28242d(int i10, AbstractC18775c abstractC18775c) {
        C21547b c21547b;
        C19964F c19964f;
        C21549d c21549d;
        T t9;
        C19964F c19964f2;
        Object next;
        T t10;
        String identifier;
        String identifier2;
        if (abstractC18775c instanceof C21547b) {
            c21547b = (C21547b) abstractC18775c;
            int i11 = c21547b.f69896f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21547b.f69896f = i11 - Integer.MIN_VALUE;
            } else {
                c21547b = new C21547b(this, abstractC18775c);
            }
        } else {
            c21547b = new C21547b(this, abstractC18775c);
        }
        C21547b c21547b2 = c21547b;
        Object obj = c21547b2.f69894d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c21547b2.f69896f;
        if (i12 == 0) {
            C8541r.m11034b(obj);
            synchronized (this) {
                this.f69912d.clear();
                Unit unit = Unit.f64582a;
            }
            List<ContentItemProtobuf> contentItemList = this.f69911c.getContentItemList();
            C19981l.m26524f(contentItemList, "getContentItemList(...)");
            List<ContentItemProtobuf> list = contentItemList;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ContentItemProtobuf) it.next()).getIdentifier());
            }
            PlaybackQueueProtobuf prevQueue = this.f69911c;
            C19981l.m26524f(prevQueue, "prevQueue");
            m28239b("Old queue", prevQueue);
            C19964F c19964f3 = new C19964F();
            c21547b2.f69891a = this;
            c21547b2.f69892b = c19964f3;
            c21547b2.f69893c = c19964f3;
            c21547b2.f69896f = 1;
            Serializable serializableM28241c = m28241c(i10, true, true, arrayList, c21547b2);
            if (serializableM28241c == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964f3;
            c21549d = this;
            t9 = serializableM28241c;
            c19964f2 = c19964f;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f2 = c21547b2.f69893c;
            c19964f = c21547b2.f69892b;
            c21549d = c21547b2.f69891a;
            C8541r.m11034b(obj);
            t9 = obj;
        }
        c19964f2.f64587a = t9;
        PlaybackQueueProtobuf playbackQueueProtobuf = (PlaybackQueueProtobuf) c19964f.f64587a;
        c21549d.getClass();
        m28239b("Downloaded queue", playbackQueueProtobuf);
        int contentItemCount = ((PlaybackQueueProtobuf) c19964f.f64587a).getContentItemCount();
        for (int i13 = 0; i13 < contentItemCount; i13++) {
            C19964F c19964f4 = new C19964F();
            c19964f4.f64587a = ((PlaybackQueueProtobuf) c19964f.f64587a).getContentItemList().get(i13);
            List<ContentItemProtobuf> contentItemList2 = c21549d.f69911c.getContentItemList();
            C19981l.m26524f(contentItemList2, "getContentItemList(...)");
            Iterator<T> it2 = contentItemList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                identifier = ((ContentItemProtobuf) next).getIdentifier();
                identifier2 = ((ContentItemProtobuf) c19964f4.f64587a).getIdentifier();
                C19981l.m26524f(identifier2, "getIdentifier(...)");
            } while (identifier.compareTo(identifier2) != 0);
            ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) next;
            if (contentItemProtobuf != null) {
                T element = c19964f4.f64587a;
                C19981l.m26524f(element, "element");
                ?? Build = contentItemProtobuf.toBuilder().mergeFrom((ContentItemProtobuf) element).build();
                C19981l.m26524f(Build, "build(...)");
                c19964f4.f64587a = Build;
                if (Build.hasAssociatedParticipantIdentifier()) {
                    boolean zHasAssociatedParticipantIdentifier = Build.hasAssociatedParticipantIdentifier();
                    ContentItemProtobuf contentItemProtobufBuild = Build;
                    if (zHasAssociatedParticipantIdentifier) {
                        String associatedParticipantIdentifier = Build.getAssociatedParticipantIdentifier();
                        C19981l.m26524f(associatedParticipantIdentifier, "getAssociatedParticipantIdentifier(...)");
                        contentItemProtobufBuild = Build;
                        if (C1732w.m2973E(associatedParticipantIdentifier, "sp.", true)) {
                            ContentItemProtobuf.Builder builder = Build.toBuilder();
                            ContentItemMetadataProtobufKt.Dsl.Companion companion = ContentItemMetadataProtobufKt.Dsl.INSTANCE;
                            ContentItemMetadataProtobuf.Builder builderNewBuilder = ContentItemMetadataProtobuf.newBuilder();
                            C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
                            ContentItemMetadataProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                            dsl_create.setParticipantIdentifier(Build.getAssociatedParticipantIdentifier());
                            contentItemProtobufBuild = builder.mergeMetadata(dsl_create._build()).build();
                        }
                    }
                    PlayerClientParticipantsUpdateMessageProtobuf queueAttributions = c21549d.f69909a.f77248l;
                    C19981l.m26524f(queueAttributions, "queueAttributions");
                    List<PlaybackQueueParticipantProtobuf> participantsList = queueAttributions.getParticipantsList();
                    C19981l.m26524f(participantsList, "getParticipantsList(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : participantsList) {
                        PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = (PlaybackQueueParticipantProtobuf) obj2;
                        if (C19981l.m26521c(playbackQueueParticipantProtobuf.getIdentifier(), contentItemProtobufBuild.getAssociatedParticipantIdentifier()) || C19981l.m26521c(playbackQueueParticipantProtobuf.getIdentity().getIdentifier(), contentItemProtobufBuild.getAssociatedParticipantIdentifier())) {
                            arrayList2.add(obj2);
                        }
                    }
                    PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf2 = (PlaybackQueueParticipantProtobuf) C10083v.m14448d0(arrayList2);
                    if (playbackQueueParticipantProtobuf2 != null) {
                        ContentItemProtobuf.Builder builder2 = contentItemProtobufBuild.toBuilder();
                        ContentItemMetadataProtobufKt.Dsl.Companion companion2 = ContentItemMetadataProtobufKt.Dsl.INSTANCE;
                        ContentItemMetadataProtobuf.Builder builderNewBuilder2 = ContentItemMetadataProtobuf.newBuilder();
                        C19981l.m26524f(builderNewBuilder2, "newBuilder(...)");
                        ContentItemMetadataProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                        String displayName = playbackQueueParticipantProtobuf2.getIdentity().getDisplayName();
                        if (displayName == null) {
                            displayName = "";
                        }
                        dsl_create2.setParticipantName(displayName);
                        dsl_create2.setParticipantIdentifier(playbackQueueParticipantProtobuf2.getIdentity().getIdentifier());
                        dsl_create2.setIsResolvableParticipant(playbackQueueParticipantProtobuf2.getIdentity().getType() == UserIdentityProtobuf.UserIdentityType.ResolvableIdentity);
                        ContentItemProtobuf contentItemProtobufBuild2 = builder2.mergeMetadata(dsl_create2._build()).build();
                        C19981l.m26524f(contentItemProtobufBuild2, "build(...)");
                        t10 = contentItemProtobufBuild2;
                    } else {
                        queueAttributions.getParticipantsCount();
                        contentItemProtobufBuild.getIdentifier();
                        contentItemProtobufBuild.getAssociatedParticipantIdentifier();
                        t10 = contentItemProtobufBuild;
                    }
                } else {
                    Build.getIdentifier();
                    t10 = Build;
                }
                c19964f4.f64587a = t10;
                c19964f.f64587a = ((PlaybackQueueProtobuf) c19964f.f64587a).toBuilder().setContentItem(i13, (ContentItemProtobuf) c19964f4.f64587a).build();
            }
        }
        m28239b("Processed queue", (PlaybackQueueProtobuf) c19964f.f64587a);
        c21549d.f69911c = (PlaybackQueueProtobuf) c19964f.f64587a;
        synchronized (c21549d) {
            try {
                c21549d.f69912d.size();
                Iterator it3 = C10083v.m14426M0(c21549d.f69912d).iterator();
                while (it3.hasNext()) {
                    c21549d.m28240a((ContentItemProtobuf) it3.next());
                }
                c21549d.f69912d.clear();
                Unit unit2 = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c19964f.f64587a;
    }
}
