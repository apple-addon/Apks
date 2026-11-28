package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.mediaapi.models.internals.Citation$$serializer;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink$$serializer;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import dk.InterfaceC18177e;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002POB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0087\u0002\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\u0002\u0010&J'\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J#\u00106\u001a\u0004\u0018\u0001052\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0015H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b:\u00109R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010;\u001a\u0004\b<\u00109R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010;\u001a\u0004\b=\u00109R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010;\u001a\u0004\bH\u00109\"\u0004\bI\u0010JR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010;\u001a\u0004\bK\u00109\"\u0004\bL\u0010JR$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010;\u001a\u0004\bM\u00109\"\u0004\bN\u0010J¨\u0006Q"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContext;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "answer", MimeTypes.BASE_TYPE_TEXT, "", "Lcom/apple/android/music/mediaapi/models/internals/Citation;", "citations", "Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;", "links", "disclaimer", "dataSetId", "searchTerm", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/Citation;[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/QueryContext;Lek/b;Ldk/e;)V", "write$Self", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Ljava/lang/String;", "getAnswer", "getText", "[Lcom/apple/android/music/mediaapi/models/internals/Citation;", "getCitations", "()[Lcom/apple/android/music/mediaapi/models/internals/Citation;", "setCitations", "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V", "[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;", "getLinks", "()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;", "setLinks", "([Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;)V", "getDisclaimer", "setDisclaimer", "(Ljava/lang/String;)V", "getDataSetId", "setDataSetId", "getSearchTerm", "setSearchTerm", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class QueryContext extends MediaEntity {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String answer;
    private Citation[] citations;
    private String dataSetId;
    private String disclaimer;
    private QueryContextLink[] links;
    private String searchTerm;
    private final String text;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<QueryContext> serializer() {
            return QueryContext$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    static {
        C19966H c19966h = C19965G.f64588a;
        $childSerializers = new InterfaceC10091c[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new C18554i0(c19966h.mo26494b(Citation.class), Citation$$serializer.INSTANCE), new C18554i0(c19966h.mo26494b(QueryContextLink.class), QueryContextLink$$serializer.INSTANCE), null, null, null};
    }

    public /* synthetic */ QueryContext(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, String str6, String str7, Citation[] citationArr, QueryContextLink[] queryContextLinkArr, String str8, String str9, String str10, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.answer = null;
        } else {
            this.answer = str6;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.text = null;
        } else {
            this.text = str7;
        }
        if ((32768 & i10) == 0) {
            this.citations = null;
        } else {
            this.citations = citationArr;
        }
        if ((65536 & i10) == 0) {
            this.links = null;
        } else {
            this.links = queryContextLinkArr;
        }
        if ((131072 & i10) == 0) {
            this.disclaimer = null;
        } else {
            this.disclaimer = str8;
        }
        if ((262144 & i10) == 0) {
            this.dataSetId = null;
        } else {
            this.dataSetId = str9;
        }
        if ((i10 & 524288) == 0) {
            this.searchTerm = null;
        } else {
            this.searchTerm = str10;
        }
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(QueryContext self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        MediaEntity.write$Self(self, output, serialDesc);
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.answer != null) {
            output.mo3434Z(serialDesc, 13, C18566o0.f59891a, self.answer);
        }
        if (output.mo24452u0(serialDesc) || self.text != null) {
            output.mo3434Z(serialDesc, 14, C18566o0.f59891a, self.text);
        }
        if (output.mo24452u0(serialDesc) || self.citations != null) {
            output.mo3434Z(serialDesc, 15, interfaceC10091cArr[15], self.citations);
        }
        if (output.mo24452u0(serialDesc) || self.links != null) {
            output.mo3434Z(serialDesc, 16, interfaceC10091cArr[16], self.links);
        }
        if (output.mo24452u0(serialDesc) || self.disclaimer != null) {
            output.mo3434Z(serialDesc, 17, C18566o0.f59891a, self.disclaimer);
        }
        if (output.mo24452u0(serialDesc) || self.dataSetId != null) {
            output.mo3434Z(serialDesc, 18, C18566o0.f59891a, self.dataSetId);
        }
        if (!output.mo24452u0(serialDesc) && self.searchTerm == null) {
            return;
        }
        output.mo3434Z(serialDesc, 19, C18566o0.f59891a, self.searchTerm);
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final Citation[] getCitations() {
        return this.citations;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 55;
    }

    public final String getDataSetId() {
        return this.dataSetId;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final QueryContextLink[] getLinks() {
        return this.links;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    public final String getText() {
        return this.text;
    }

    public final void setCitations(Citation[] citationArr) {
        this.citations = citationArr;
    }

    public final void setDataSetId(String str) {
        this.dataSetId = str;
    }

    public final void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public final void setLinks(QueryContextLink[] queryContextLinkArr) {
        this.links = queryContextLinkArr;
    }

    public final void setSearchTerm(String str) {
        this.searchTerm = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        ArrayList arrayList;
        ArrayList arrayList2;
        com.apple.android.music.model.QueryContext queryContext = new com.apple.android.music.model.QueryContext();
        queryContext.setAnswer(this.answer);
        queryContext.setText(this.text);
        queryContext.setDataSetId(this.dataSetId);
        queryContext.setSearchTerm(this.searchTerm);
        queryContext.setDisclaimer(this.disclaimer);
        Citation[] citationArr = this.citations;
        if (citationArr != null) {
            if (queryContext.getCitations() != null) {
                arrayList = null;
            } else if (citationArr.length == 0) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
            }
            for (Citation citation : citationArr) {
                com.apple.android.music.model.QueryContext.Citation citation2 = new com.apple.android.music.model.QueryContext.Citation();
                citation2.setId(citation.getId());
                citation2.setSource(citation.getSource());
                citation2.setUrl(citation.getUrl());
                if (arrayList != null) {
                    arrayList.add(citation2);
                }
            }
        } else {
            arrayList = null;
        }
        queryContext.setCitations(arrayList != null ? (com.apple.android.music.model.QueryContext.Citation[]) arrayList.toArray(new com.apple.android.music.model.QueryContext.Citation[0]) : null);
        QueryContextLink[] queryContextLinkArr = this.links;
        if (queryContextLinkArr != null) {
            if (queryContext.getLinks() != null) {
                arrayList2 = null;
            } else if (queryContextLinkArr.length == 0) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList();
            }
            for (QueryContextLink queryContextLink : queryContextLinkArr) {
                com.apple.android.music.model.QueryContext.QueryContextLink queryContextLink2 = new com.apple.android.music.model.QueryContext.QueryContextLink();
                queryContextLink2.setLabel(queryContextLink.getLabel());
                queryContextLink2.setText(queryContextLink.getText());
                queryContextLink2.setUrl(queryContextLink.getUrl());
                if (arrayList2 != null) {
                    arrayList2.add(queryContextLink2);
                }
            }
            queryContext.setLinks(arrayList2 != null ? (com.apple.android.music.model.QueryContext.QueryContextLink[]) arrayList2.toArray(new com.apple.android.music.model.QueryContext.QueryContextLink[0]) : null);
        }
        return queryContext;
    }

    public QueryContext() {
    }
}
